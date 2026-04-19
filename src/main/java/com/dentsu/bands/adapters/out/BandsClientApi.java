package com.dentsu.bands.adapters.out;

import com.dentsu.bands.config.BandsCache;
import com.dentsu.bands.domain.exception.ExternalServiceException;
import com.dentsu.bands.domain.model.BandsRecord;
import com.dentsu.bands.ports.out.BandsImportService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;

@Component
public class BandsClientApi implements BandsImportService {

    private final WebClient webClient;
    private final BandsCache cache;

    public BandsClientApi(WebClient webClient, BandsCache cache) {
        this.webClient = webClient;
        this.cache = cache;
    }

    @Override
    @CircuitBreaker(name = "bandsApi", fallbackMethod = "fallback")
    @Retry(name = "bandsApi")
    public List<BandsRecord> findAll() {

        String key = "bands::all";

        List<BandsRecord> cached = cache.get(key);
        if (cached != null) {
            return cached;
        }

        try {
            List<BandsRecord> result = webClient.get()
                    .uri("https://bands-api.vercel.app/api/bands")
                    .retrieve()
                    .bodyToFlux(BandsRecord.class)
                    .collectList()
                    .timeout(Duration.ofSeconds(5))
                    .block();

            if (result != null && !result.isEmpty()) {
                cache.put(key, result);
            }

            return result != null ? result : List.of();

        } catch (Exception ex) {
            throw new ExternalServiceException("Erro ao consumir API", ex);
        }
    }

    public List<BandsRecord> fallback(Throwable ex) {

        /*
            * Em caso de falha,
            * poderiamos utilizar aqui uma chamada a um banco de dados
            * ou outro serviço de cache mais robusto.
            * Implementação apenas para exemplo, utilizando o cache em memória simples.
         */
        List<BandsRecord> cached = cache.get("bands::all");
        return cached != null ? cached : List.of();
    }
}

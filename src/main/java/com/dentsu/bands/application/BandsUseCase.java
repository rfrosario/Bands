package com.dentsu.bands.application;

import com.dentsu.bands.domain.model.BandsRecord;
import com.dentsu.bands.ports.out.BandsImportService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class BandsUseCase {

    private final BandsImportService bandsImportService;

    public BandsUseCase(BandsImportService bandsImportService) {
        this.bandsImportService = bandsImportService;
    }

    public List<BandsRecord> findAll(String name, String sortBy) {

        Stream<BandsRecord> stream = bandsImportService.findAll().stream();

        if (name != null && !name.isBlank()) {
            String normalized = name.toLowerCase(Locale.ROOT);
            stream = stream.filter(b ->
                    b.name() != null &&
                            b.name().toLowerCase(Locale.ROOT).contains(normalized)
            );
        }

        if (sortBy != null && !sortBy.isBlank()) {

            Comparator<BandsRecord> comparator = SORTS.get(sortBy.toLowerCase());

            if (comparator == null) {
                throw new IllegalArgumentException("Campo inválido para ordenação: " + sortBy);
            }

            stream = stream.sorted(comparator);
        }

        return stream.toList();
    }



    private static final Map<String, Comparator<BandsRecord>> SORTS = Map.of(
            "name", Comparator.comparing(
                    BandsRecord::name,
                    Comparator.nullsLast(String::compareToIgnoreCase)
            ),
            "numplays", Comparator.comparing(
                    BandsRecord::numPlays
            ).reversed()
    );
}

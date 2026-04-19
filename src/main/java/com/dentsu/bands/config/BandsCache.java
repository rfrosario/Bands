package com.dentsu.bands.config;


import com.dentsu.bands.domain.model.BandsRecord;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BandsCache {

    private static final long TTL_SECONDS = 15;

    private final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();

    public List<BandsRecord> get(String key) {
        CacheEntry entry = cache.get(key);

        if (entry == null || entry.isExpired()) {
            cache.remove(key);
            return null;
        }

        return entry.data();
    }

    public void put(String key, List<BandsRecord> data) {
        cache.put(key, new CacheEntry(data));
    }

    private static class CacheEntry {
        private final List<BandsRecord> data;
        private final Instant createdAt;

        CacheEntry(List<BandsRecord> data) {
            this.data = data;
            this.createdAt = Instant.now();
        }

        boolean isExpired() {
            return Instant.now().isAfter(createdAt.plusSeconds(TTL_SECONDS));
        }

        List<BandsRecord> data() {
            return data;
        }
    }
}

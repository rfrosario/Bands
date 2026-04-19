package com.dentsu.bands.config;

import com.dentsu.bands.domain.model.BandsRecord;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.dentsu.bands.utils.BandsRecordBuilder.builderList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class BandsCacheTest {

    private final BandsCache cache = new BandsCache();

    private final List<BandsRecord> data = builderList();

    @Test
    void shouldStoreAndRetrieveFromCache() {

        cache.put("bands::all", data);

        List<BandsRecord> result = cache.get("bands::all");

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("Three Days Grace", result.get(0).name());
        assertEquals("Linkin Park", result.get(2).name());
    }

    @Test
    void shouldReturnNullWhenCacheExpired() throws InterruptedException {

        cache.put("bands::all", data);

        Thread.sleep(15100);

        List<BandsRecord> result = cache.get("bands::all");

        assertNull(result);
    }

    @Test
    void shouldReturnNullWhenKeyDoesNotExist() {
        List<BandsRecord> result = cache.get("invalido");

        assertNull(result);
    }

}
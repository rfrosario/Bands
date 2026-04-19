package com.dentsu.bands.application;

import com.dentsu.bands.domain.model.BandsRecord;
import com.dentsu.bands.ports.out.BandsImportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

class BandsUseCaseTest {

    private BandsImportService service;
    private BandsUseCase useCase;

    @BeforeEach
    void setup() {
        service = Mockito.mock(BandsImportService.class);
        useCase = new BandsUseCase(service);
    }

    private List<BandsRecord> mockBands() {
        return List.of(
                new BandsRecord("Three Days Grace", "image", "Three Days Grace is a Canadian rock band...",
                        "8935203", "21313", List.of("musicHistory")),
                new BandsRecord("Metalica", "image", "Metalica is a rock band...",
                        "8313192", "21213313", List.of("musicHistory")),
                new BandsRecord("Linkin Park", "image", "Linkin Park is a Canadian rock band...",
                        "9000000", "31321", List.of("musicHistory"))
        );
    }

    @Test
    void shouldReturnAllBandsWithoutFilter() {
        when(service.findAll()).thenReturn(mockBands());

        List<BandsRecord> result = useCase.findAll(null, null);

        assertEquals(3, result.size());
    }

    @Test
    void shouldFilterByName() {
        when(service.findAll()).thenReturn(mockBands());

        List<BandsRecord> result = useCase.findAll("Metalica", null);

        assertEquals(1, result.size());
        assertEquals("Metalica", result.get(0).name());
    }

    @Test
    void shouldSortByName() {
        when(service.findAll()).thenReturn(mockBands());

        List<BandsRecord> result = useCase.findAll(null, "name");

        assertEquals("Linkin Park", result.get(0).name());
        assertEquals("Metalica", result.get(1).name());
        assertEquals("Three Days Grace", result.get(2).name());

    }

    @Test
    void shouldSortByNumPlaysDesc() {
        when(service.findAll()).thenReturn(mockBands());

        List<BandsRecord> result = useCase.findAll(null, "numPlays");
        assertEquals("Linkin Park", result.get(0).name());
        assertEquals("9000000", result.get(0).numPlays());

        assertEquals("Three Days Grace", result.get(1).name());
        assertEquals("8935203", result.get(1).numPlays());


    }

    @Test
    void shouldFilterAndSort() {
        when(service.findAll()).thenReturn(mockBands());

        List<BandsRecord> result = useCase.findAll("a", "name");

        assertFalse(result.isEmpty());
        assertTrue(result.get(0).name().compareToIgnoreCase(result.get(1).name()) <= 0);
    }

    @Test
    void shouldThrowExceptionForInvalidSort() {
        when(service.findAll()).thenReturn(mockBands());

        assertThrows(IllegalArgumentException.class,
                () -> useCase.findAll(null, "invalid"));
    }

}
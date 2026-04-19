package com.dentsu.bands.domain.model;

import java.util.List;

public record BandsRecord(
        String name,
        String image,
        String biography,
        String numPlays,
        String id,
        List<String> albums
) {
}

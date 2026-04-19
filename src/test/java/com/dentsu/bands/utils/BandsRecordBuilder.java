package com.dentsu.bands.utils;

import com.dentsu.bands.domain.model.BandsRecord;

import java.util.List;

public class BandsRecordBuilder {

    public static BandsRecord builder() {
        return new BandsRecord("Three Days Grace", "image", "Three Days Grace is a Canadian rock band...",
                "8935203", "21313", List.of("musicHistory"));
    }

    public static List<BandsRecord> builderList() {
        return List.of(
                new BandsRecord("Three Days Grace", "image", "Three Days Grace is a Canadian rock band...",
                        "8935203", "21313", List.of("musicHistory")),
                new BandsRecord("Metalica", "image", "Metalica is a rock band...",
                        "8313192", "21213313", List.of("musicHistory")),
                new BandsRecord("Linkin Park", "image", "Linkin Park is a Canadian rock band...",
                        "9000000", "31321", List.of("musicHistory"))
        );
    }
}

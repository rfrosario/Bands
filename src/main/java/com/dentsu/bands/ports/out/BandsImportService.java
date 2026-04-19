package com.dentsu.bands.ports.out;

import com.dentsu.bands.domain.model.BandsRecord;

import java.util.List;

public interface BandsImportService {

    List<BandsRecord> findAll();

}

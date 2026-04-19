package com.dentsu.bands.adapters.in;

import com.dentsu.bands.application.BandsUseCase;
import com.dentsu.bands.domain.model.BandsRecord;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bands")
public class BandsController {

    private final BandsUseCase useCase;

    public BandsController(BandsUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping
    public List<BandsRecord> findAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String sortBy
    ) {
        return useCase.findAll(name, sortBy);
    }


}

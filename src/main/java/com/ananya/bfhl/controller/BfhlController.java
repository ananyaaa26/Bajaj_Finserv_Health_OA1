package com.ananya.bfhl.controller;

import com.ananya.bfhl.dto.BfhlRequest;
import com.ananya.bfhl.dto.BfhlResponse;
import com.ananya.bfhl.service.BfhlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class BfhlController {

    private final BfhlService bfhlService;

    @PostMapping("/bfhl")
    public BfhlResponse processData(
            @RequestBody BfhlRequest request) {

        return bfhlService.processData(request);
    }

    @GetMapping("/health")
    public String health() {

        return "Application Running";
    }
}
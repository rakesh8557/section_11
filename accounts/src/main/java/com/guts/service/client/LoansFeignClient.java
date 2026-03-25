package com.guts.service.client;

import com.guts.dto.LoanDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "loans", fallback = LoansFallBack.class)
public interface LoansFeignClient {

    @GetMapping(value = "/api/v1/fetch", produces = "application/json")
    public ResponseEntity<LoanDTO> fetchLoan(@RequestHeader("gutsbank-correlation-id") String correlationId, @RequestParam("mobileNumber") String mobileNumber);
}
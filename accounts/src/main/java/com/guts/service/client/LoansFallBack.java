package com.guts.service.client;

import com.guts.dto.LoanDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class LoansFallBack implements LoansFeignClient{
    @Override
    public ResponseEntity<LoanDTO> fetchLoan(String correlationId, String mobileNumber) {
        return null;
    }
}
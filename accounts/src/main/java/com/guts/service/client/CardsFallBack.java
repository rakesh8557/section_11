package com.guts.service.client;

import com.guts.dto.CardsDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class CardsFallBack implements CardsFeignClient {
    @Override
    public ResponseEntity<CardsDTO> getCard(String correlationId, String mobileNumber) {
        return null;
    }
}

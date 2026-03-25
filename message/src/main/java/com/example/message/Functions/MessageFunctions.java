package com.example.message.Functions;

import com.example.message.dto.AccountMessageDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class MessageFunctions {

    private static final Logger log = LoggerFactory.getLogger(MessageFunctions.class);

    @Bean
    public Function<AccountMessageDTO, AccountMessageDTO> email() {
        return accountMessageDTO -> {
            log.info("Sending email with details : {}", accountMessageDTO.toString());
            return accountMessageDTO;
        };
    }

    @Bean
    public Function<AccountMessageDTO, Long> sms() {
        return accountMessageDTO -> {
            log.info("Sending sms with details : {}", accountMessageDTO.toString());
            return accountMessageDTO.accountNumber();
        };
    }
}

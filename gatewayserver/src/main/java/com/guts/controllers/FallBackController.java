package com.guts.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallBackController {

    @GetMapping("/contactSupport")
    public Mono<String> contactSupport() {
        return Mono.just("an error occurred. Please try after some time or contact support team");
    }
}

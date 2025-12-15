package com.example.caller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@RestController
public class CallerController {

    private final WebClient webClient;

    public CallerController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping("/")
    public Mono<String> index() {
        
        return webClient.get().uri("http://gs-spring-boot-k8s/name")
                .retrieve()
                .toEntity(String.class)
                .map(entity -> {
                    String host = entity.getHeaders().getFirst("k8s-host");
                    return "Hello " + entity.getBody() + " from " + host;
                });
    }
}
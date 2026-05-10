package com.interservice.consumer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {


    @Bean
    public WebClient webClient() {
        WebClient.Builder builder1 = WebClient.builder();
        return builder1
                .baseUrl("http://localhost:8081")
                .build();
    }
}

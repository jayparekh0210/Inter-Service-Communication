package com.interservice.consumer.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class RestTemplateService {

    private final RestTemplate restTemplate;

    public String getInstanceInfo(){
        String INITIAL_URL = "http://localhost:8081";
        return restTemplate.getForObject(INITIAL_URL +"/instance-info", String.class);
    }
}

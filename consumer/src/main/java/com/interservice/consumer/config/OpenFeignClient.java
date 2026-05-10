package com.interservice.consumer.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value = "provider", url = "http://localhost:8081")
public interface OpenFeignClient {

    @GetMapping("/instance-info")
    String getInstanceInfo();
}

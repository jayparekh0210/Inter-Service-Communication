package com.interservice.consumer.services;

import com.interservice.consumer.config.OpenFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OpenFeignService {

    private final OpenFeignClient openFeignClient;

    public String getInstanceInfo(){
        return openFeignClient.getInstanceInfo();
    }
}

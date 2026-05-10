package com.interservice.consumer.controllers.openfeign;

import com.interservice.consumer.services.OpenFeignService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/feign")
@RequiredArgsConstructor
public class OpenFeignController {

    private final OpenFeignService openFeignService;

    @RequestMapping("instance")
    public String getInstance(){
        return openFeignService.getInstanceInfo();
    }
}

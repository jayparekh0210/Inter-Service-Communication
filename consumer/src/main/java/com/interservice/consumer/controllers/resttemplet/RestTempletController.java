package com.interservice.consumer.controllers.resttemplet;

import com.interservice.consumer.services.RestTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/rest-templet")
@RequiredArgsConstructor
public class RestTempletController {

    private final RestTemplateService restTemplateService;

    @RequestMapping("instance")
    public String getInstance(){
        return restTemplateService.getInstanceInfo();
    }

}

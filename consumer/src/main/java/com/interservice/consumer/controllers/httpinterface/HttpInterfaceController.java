package com.interservice.consumer.controllers.httpinterface;

import com.interservice.consumer.services.HttpInterfaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/http-interface")
@RequiredArgsConstructor
public class HttpInterfaceController {

    private final HttpInterfaceService httpInterfaceService;

    @RequestMapping("instance")
    public String getInstance(){
        return httpInterfaceService.getInstanceInfo();
    }


}

package com.interservice.consumer.config;

import com.interservice.consumer.services.HttpInterfaceService;
import com.interservice.consumer.services.WebClientService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.client.support.RestTemplateAdapter;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.util.DefaultUriBuilderFactory;

@Configuration
public class HttpInterfaceConfig {


//    @Bean
//    public HttpInterfaceService httpInterfaceService() {
//        RestClient restClient = RestClient.create("http://localhost:8081");
//        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder()
//                .exchangeAdapter(RestClientAdapter.create(restClient))
//                .build();
//
//        return proxyFactory.createClient(HttpInterfaceService.class);
//
//    }

//    @Bean
//    public HttpInterfaceService httpInterfaceWebClientService(){
//        WebClient webClient = WebClient.create("http://localhost:8081");
//        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder()
//                .exchangeAdapter(WebClientAdapter.create(webClient))
//                .build();
//        return proxyFactory.createClient(HttpInterfaceService.class);
//    }

    @Bean
    public HttpInterfaceService httpInterfaceRestTemplateService(){
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setUriTemplateHandler(new DefaultUriBuilderFactory("http://localhost:8081"));
        RestTemplateAdapter restTemplateAdapter = RestTemplateAdapter.create(restTemplate);
        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder()
                .exchangeAdapter(restTemplateAdapter)
                .build();
        return proxyFactory.createClient(HttpInterfaceService.class);

    }
}

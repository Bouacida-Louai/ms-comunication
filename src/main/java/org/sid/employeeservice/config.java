package org.sid.employeeservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@EnableFeignClients(basePackages = "org.sid.employeeservice.client")
public class config {

    @Value("${address-service.base-url}")
    private String baseUrl;

//    @Bean
//    public RestTemplate restTemplate() {
//        return new RestTemplate();
//    }
//    @Bean
//    public WebClient webClient() {
//        return WebClient.builder()
//                .baseUrl(baseUrl)
//                .build();
//    }
}

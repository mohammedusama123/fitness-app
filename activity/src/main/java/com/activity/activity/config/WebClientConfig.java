package com.activity.activity.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @LoadBalanced // resolves service names via Eureka
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient userValidationWebClient(WebClient.Builder webClient) {
        return webClient
                .baseUrl("http://USER-SERVICE")
                .build();
    }

}
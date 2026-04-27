package com.example.BFF.Service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${services.user.url}")
    private String userUrl;

    @Value("${services.order.url}")
    private String orderUrl;

    @Bean("userClient")
    public WebClient userWebClient() {
        return WebClient.builder()
                .baseUrl(userUrl)
                .build();
    }

    @Bean("orderClient")
    public WebClient orderWebClient() {
        return WebClient.builder()
                .baseUrl(orderUrl)
                .build();
    }
}
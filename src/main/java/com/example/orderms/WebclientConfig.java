package com.example.orderms;

import org.springframework.boot.actuate.autoconfigure.metrics.MetricsProperties;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebclientConfig {

    @Bean
    @LoadBalanced // client-side-load-balancing
    public WebClient.Builder builder() {
        return WebClient.builder().baseUrl("http://userms");
    }

    @Bean // inject inside Webclient method
    public WebClient webClient(WebClient.Builder builder){
        return builder.build();
    }
}

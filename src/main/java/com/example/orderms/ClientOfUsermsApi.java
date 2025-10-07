package com.example.orderms;

import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
public class ClientOfUsermsApi {

    private static final Logger LOGGER = LoggerFactory.getLogger(ClientOfUsermsApi.class);

    @Autowired
    private WebClient webClient;

    @GetMapping("/client-users")
    @CircuitBreaker(name="usermsclient", fallbackMethod="usermsfallback")
    public Mono getUserFromUserms(){
        LOGGER.info("Call from Orderms to Userms");
        return webClient.get().uri("/users").retrieve().bodyToMono(Object.class);
    }

    private Mono usermsfallback(CallNotPermittedException ex){
        LOGGER.error("Fallback in open state of Circuit breaker is invoked");
        return Mono.just(new String[]{"a","b","c"});
    }
}

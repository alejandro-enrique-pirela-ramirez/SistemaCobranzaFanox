package com.SistemaCobranza.CobranzaP;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean; 
import org.springframework.web.client.RestTemplate; 

@SpringBootApplication
public class CobranzaPApplication {

    public static void main(String[] args) {
        SpringApplication.run(CobranzaPApplication.class, args);
    }

    @Bean
    RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
package dev.renzozukeram.shop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class GraphQlClientConfig {

    @Bean
    public HttpGraphQlClient inventoryGraphQlClient() {
        WebClient webClient = WebClient.builder()
                .baseUrl("http://server:8080/inventory/graphql")
                .build();
        return HttpGraphQlClient.builder(webClient).build();
    }

    @Bean
    public HttpGraphQlClient recommendationGraphQlClient() {
        WebClient webClient = WebClient.builder()
                .baseUrl("http://server:8080/recommendation/graphql")
                .build();
        return HttpGraphQlClient.builder(webClient).build();
    }
}

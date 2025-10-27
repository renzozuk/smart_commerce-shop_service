package dev.renzozukeram.shop.accesses;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.UUID;

@Component
public class RecommendationAccessService {
    private final WebClient webClient;

    public RecommendationAccessService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080/recommendation").build();
    }

    public Flux<UUID> getRecommendedProductIdsForCustomer(Map<String, Object> requestBody) {
        return webClient.post()
                .uri("/chat")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToFlux(UUID.class);
    }
}
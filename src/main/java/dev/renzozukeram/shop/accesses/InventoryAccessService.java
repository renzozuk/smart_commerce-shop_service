package dev.renzozukeram.shop.accesses;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Component
public class InventoryAccessService {
    private final WebClient webClient;

    public InventoryAccessService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080/inventory").build();
    }

    public Flux<Object> getAllProducts() {
        return webClient.get()
                .uri("/product")
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Flux<Object> getProductsByIdList(List<UUID> idList) {

        StringBuilder pathBuilder = new StringBuilder("/product/id_list");

        if (!idList.isEmpty()) {
            pathBuilder.append("?idList=").append(idList.getFirst());
        }

        if (idList.size() > 1) {
            for (int i = 1; i < idList.size(); i++) {
                pathBuilder.append("&idList=").append(idList.get(i));
            }
        }

        return webClient.get()
                .uri(pathBuilder.toString())
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Mono<Object> getConsumerById(UUID id) {
        return webClient.get()
                .uri("/consumer/" + id)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Flux<Object> getViewsByConsumerId(UUID consumerId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/view")
                        .queryParam("consumerId", consumerId)
                        .build())
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Flux<Object> getPurchasesByConsumerId(UUID consumerId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/purchase")
                        .queryParam("consumerId", consumerId)
                        .build())
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Mono<Object> createPurchase(Object purchasePostRequest) {
        return webClient.post()
                .uri("/purchase")
                .bodyValue(purchasePostRequest)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Flux<Object> getReturnsByConsumerId(UUID consumerId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/return")
                        .queryParam("consumerId", consumerId)
                        .build())
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Mono<Object> createReturn(Object returnPostRequest) {
        return webClient.post()
                .uri("/return")
                .bodyValue(returnPostRequest)
                .retrieve()
                .bodyToMono(Object.class);
    }
}
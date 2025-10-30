package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.clients.InventoryClient;
import dev.renzozukeram.shop.clients.RecommendationClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final InventoryClient inventoryClient;
    private final RecommendationClient recommendationClient;

    @Autowired
    public RecommendationService(InventoryClient inventoryClient, RecommendationClient recommendationClient) {
        this.inventoryClient = inventoryClient;
        this.recommendationClient = recommendationClient;
    }

    public Flux<Object> recommendation(UUID consumerId) {

        Mono<Object> consumerMono = inventoryClient.getConsumerById(consumerId);
        Mono<List<Object>> viewsMono = inventoryClient.getViewsByConsumerId(consumerId).collectList();
        Mono<List<Object>> purchasesMono = inventoryClient.getPurchasesByConsumerId(consumerId).collectList();
        Mono<List<Object>> returnsMono = inventoryClient.getReturnsByConsumerId(consumerId).collectList();
        Mono<List<Object>> productsMono = inventoryClient.getAllProducts().collectList();

        return Mono.zip(consumerMono, viewsMono, purchasesMono, returnsMono, productsMono)
                .map(tuple -> new RecommendationClient.PromptInput(tuple.getT1(), tuple.getT2(), tuple.getT3(), tuple.getT4(), tuple.getT5()))
                .flatMap(body -> recommendationClient.getRecommendedProductIdsForCustomer(body).collectList())
                .map(uuidList -> uuidList.stream()
                        .limit(5)
                        .collect(Collectors.toList()))
                .flatMapMany(inventoryClient::getAllProductsByIdList);
    }
}

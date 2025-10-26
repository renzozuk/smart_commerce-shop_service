package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.feignClients.InventoryAccessService;
import dev.renzozukeram.shop.feignClients.RecommendationAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final InventoryAccessService inventoryAccessService;
    private final RecommendationAccessService recommendationAccessService;

    @Autowired
    public RecommendationService(InventoryAccessService inventoryAccessService, RecommendationAccessService recommendationAccessService) {
        this.inventoryAccessService = inventoryAccessService;
        this.recommendationAccessService = recommendationAccessService;
    }

    public Flux<Object> recommendation(UUID consumerId) {

        Mono<List<Object>> viewsMono = inventoryAccessService.getViewsByConsumerId(consumerId).collectList();
        Mono<List<Object>> purchasesMono = inventoryAccessService.getPurchasesByConsumerId(consumerId).collectList();
        Mono<List<Object>> returnsMono = inventoryAccessService.getReturnsByConsumerId(consumerId).collectList();
        Mono<List<Object>> productsMono = inventoryAccessService.getAllProducts().collectList();

        return Mono.zip(viewsMono, purchasesMono, returnsMono, productsMono)
                .map(tuple -> {
                    Map<String, Object> requestBody = new HashMap<>();
                    requestBody.put("userDateOfBirth", "1977-01-01");
                    requestBody.put("userGender", "MALE");
                    requestBody.put("userViews", tuple.getT1());
                    requestBody.put("userPurchases", tuple.getT2());
                    requestBody.put("userReturns", tuple.getT3());
                    requestBody.put("products", tuple.getT4());
                    return requestBody;
                })
                .flatMap(body -> recommendationAccessService.getRecommendedProductIdsForCustomer(body).collectList())
                .map(idList -> idList.stream()
                        .limit(5)
                        .collect(Collectors.toList()))
                .map(stringIdList -> stringIdList.stream()
                        .map(UUID::fromString)
                        .collect(Collectors.toList()))
                .flatMapMany(inventoryAccessService::getProductsByIdList);
    }
}

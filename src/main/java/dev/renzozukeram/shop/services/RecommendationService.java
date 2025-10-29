package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.clients.InventoryClient;
import dev.renzozukeram.shop.clients.RecommendationClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class RecommendationService {

    private final InventoryClient inventoryClient;
    private final RecommendationClient recommendationClient;

    @Autowired
    public RecommendationService(InventoryClient inventoryClient, RecommendationClient recommendationClient) {
        this.inventoryClient = inventoryClient;
        this.recommendationClient = recommendationClient;
    }

    public List<Object> recommendation(@RequestParam String consumerId) {

        var userInfo = inventoryClient.getConsumerById(consumerId);
        var userViews = inventoryClient.getViewsByConsumerId(consumerId);
        var userPurchases = inventoryClient.getPurchasesByConsumerId(consumerId);
        var userReturns = inventoryClient.getReturnsByConsumerId(consumerId);
        var products = inventoryClient.getAllProducts();

        var recommendedProductsIds = recommendationClient.getRecommendedProductIdsForCustomer(new RecommendationClient.PromptInput(userInfo, userViews, userPurchases, userReturns, products));

        return inventoryClient.getAllProductsByIdList(recommendedProductsIds).stream().limit(5).toList();
    }
}

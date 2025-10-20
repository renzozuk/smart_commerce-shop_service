package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.feignClients.InventoryAccessService;
import dev.renzozukeram.shop.feignClients.RecommendationAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RecommendationService {

    private final InventoryAccessService inventoryAccessService;
    private final RecommendationAccessService recommendationAccessService;

    @Autowired
    public RecommendationService(InventoryAccessService inventoryAccessService, RecommendationAccessService recommendationAccessService) {
        this.inventoryAccessService = inventoryAccessService;
        this.recommendationAccessService = recommendationAccessService;
    }

    public List<Object> recommendation(@RequestParam String consumerId) {

        Map<String, Object> requestBody = new HashMap<>();

        requestBody.put("userDateOfBirth", "1977-01-01");
        requestBody.put("userGender", "MALE");
        requestBody.put("userViews", inventoryAccessService.getViewsByConsumerId(consumerId));
        requestBody.put("userPurchases", inventoryAccessService.getPurchasesByConsumerId(consumerId));
        requestBody.put("userReturns", inventoryAccessService.getReturnsByConsumerId(consumerId));
        requestBody.put("products", inventoryAccessService.getAllProducts());

        var idList = recommendationAccessService.getRecommendedProductIdsForCustomer(requestBody);

        return inventoryAccessService.getProductsByIdList(idList.size() > 5 ? idList.subList(0, 5) : idList);
    }
}

package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.feignClients.InventoryAccessService;
import dev.renzozukeram.shop.feignClients.RecommendationAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class Test {

    @Autowired
    private InventoryAccessService inventoryAccessService;

    @Autowired
    private RecommendationAccessService recommendationAccessService;

    @GetMapping("/product")
    public List<Object> product() {
        return inventoryAccessService.getAllProducts();
    }

    @GetMapping("/view")
    public List<Object> view(@RequestParam String consumerId) {
        return inventoryAccessService.getViewsByConsumerId(consumerId);
    }

    @GetMapping("/purchase")
    public List<Object> purchase(@RequestParam String consumerId) {
        return inventoryAccessService.getPurchasesByConsumerId(consumerId);
    }

    @GetMapping("/return")
    public List<Object> returnProduct(@RequestParam String consumerId) {
        return inventoryAccessService.getReturnsByConsumerId(consumerId);
    }

    @GetMapping("/recommendation")
    public List<Object> recommendation(@RequestParam String consumerId) {

        Map<String, Object> requestBody = new HashMap<>();

        List<String> emptyList = new ArrayList<>();

        requestBody.put("userDateOfBirth", "1977-01-01");
        requestBody.put("userGender", "MALE");
        requestBody.put("userViews", emptyList);
        requestBody.put("userPurchases", emptyList);
        requestBody.put("userReturns", emptyList);
        requestBody.put("products", inventoryAccessService.getAllProducts());

        var idList = recommendationAccessService.getRecommendedProductIdsForCustomer(requestBody);

        return inventoryAccessService.getProductsByIdList(idList.size() > 5 ? idList.subList(0, 5) : idList);
    }
}

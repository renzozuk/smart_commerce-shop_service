package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.feignClients.InventoryAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class ShopService {

    private final InventoryAccessService inventoryAccessService;

    @Autowired
    public ShopService(InventoryAccessService inventoryAccessService) {
        this.inventoryAccessService = inventoryAccessService;
    }

    public Mono<Object> buyProduct(Object purchasePostRequest) {
        return inventoryAccessService.createPurchase(purchasePostRequest);
    }

    public Mono<Object> returnProduct(Object returnPostRequest) {
        return inventoryAccessService.createReturn(returnPostRequest);
    }
}

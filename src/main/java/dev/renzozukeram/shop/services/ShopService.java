package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.clients.InventoryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ShopService {

    private final InventoryClient inventoryClient;

    @Autowired
    public ShopService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    public Flux<Object> getAllProducts() {
        return inventoryClient.getAllProducts();
    }

    //    public Mono<Object> buyProduct(Object purchasePostRequest) {
//        return inventoryAccessService.createPurchase(purchasePostRequest);
//    }
//
//    public Mono<Object> returnProduct(Object returnPostRequest) {
//        return inventoryAccessService.createReturn(returnPostRequest);
//    }
}

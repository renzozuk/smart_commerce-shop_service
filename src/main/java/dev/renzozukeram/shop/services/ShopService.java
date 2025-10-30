package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.clients.InventoryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {

    private final InventoryClient inventoryClient;

    @Autowired
    public ShopService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    public List<Object> getAllProducts() {
        return inventoryClient.getAllProducts();
    }

//    public Object buyProduct(Object purchasePostRequest, String consumerId) {
//        return inventoryAccessService.createPurchase(purchasePostRequest, consumerId);
//    }
//
//    public Object returnProduct(Object returnPostRequest, String consumerId) {
//        return inventoryAccessService.createReturn(returnPostRequest, consumerId);
//    }
}

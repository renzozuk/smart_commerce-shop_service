package dev.renzozukeram.shop.services;

import dev.renzozukeram.shop.feignClients.InventoryAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {

    private final InventoryAccessService inventoryAccessService;

    @Autowired
    public ShopService(InventoryAccessService inventoryAccessService) {
        this.inventoryAccessService = inventoryAccessService;
    }

    public List<Object> getAllProducts() {
        return inventoryAccessService.getAllProducts();
    }

    public Object buyProduct(Object purchasePostRequest, String consumerId) {
        return inventoryAccessService.createPurchase(purchasePostRequest, consumerId);
    }

    public Object returnProduct(Object returnPostRequest, String consumerId) {
        return inventoryAccessService.createReturn(returnPostRequest, consumerId);
    }
}

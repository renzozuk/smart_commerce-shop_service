package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@EnableCaching
public class ShopController {

    @Autowired
    private ShopService shopService;

    @GetMapping("/products")
    public ResponseEntity<Object> getProducts() {
        return new ResponseEntity<>(shopService.getAllProducts(), HttpStatus.OK);
    }

    @PostMapping("/buy")
    public ResponseEntity<Object> buyProduct(@RequestBody Object purchasePostRequest, @RequestParam String consumerId) {
        return new ResponseEntity<>(shopService.buyProduct(purchasePostRequest, consumerId), HttpStatus.OK);
    }

    @PostMapping("/return")
    public ResponseEntity<Object> returnProduct(@RequestBody Object returnPostRequest, @RequestParam String consumerId) {
        return new ResponseEntity<>(shopService.returnProduct(returnPostRequest, consumerId), HttpStatus.OK);
    }
}

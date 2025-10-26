package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping
public class ShopController {

    @Autowired
    private ShopService shopService;

    @PostMapping("/buy")
    public Mono<Object> buyProduct(@RequestBody Object purchasePostRequest) {
        return shopService.buyProduct(purchasePostRequest);
    }

    @PostMapping("/return")
    public Mono<Object> returnProduct(@RequestBody Object returnPostRequest) {
        return shopService.returnProduct(returnPostRequest);
    }
}

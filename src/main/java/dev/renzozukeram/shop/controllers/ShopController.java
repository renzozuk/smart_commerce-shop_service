package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

@Controller
@Cacheable
public class ShopController {

    @Autowired
    private ShopService shopService;

    @QueryMapping
    public Flux<Object> getProducts() {
        return shopService.getAllProducts();
    }

//    @PostMapping("/buy")
//    public Mono<Object> buyProduct(@RequestBody Object purchasePostRequest) {
//        return shopService.buyProduct(purchasePostRequest);
//    }
//
//    @PostMapping("/return")
//    public Mono<Object> returnProduct(@RequestBody Object returnPostRequest) {
//        return shopService.returnProduct(returnPostRequest);
//    }
}

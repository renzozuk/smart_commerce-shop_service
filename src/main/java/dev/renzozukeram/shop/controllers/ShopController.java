package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@EnableCaching
public class ShopController {

    @Autowired
    private ShopService shopService;

    @QueryMapping
    public List<Object> getProducts() {
        return shopService.getAllProducts();
    }

//    @PostMapping("/buy")
//    public ResponseEntity<Object> buyProduct(@RequestBody Object purchasePostRequest, @RequestParam String consumerId) {
//        return new ResponseEntity<>(shopService.buyProduct(purchasePostRequest, consumerId), HttpStatus.OK);
//    }
//
//    @PostMapping("/return")
//    public ResponseEntity<Object> returnProduct(@RequestBody Object returnPostRequest, @RequestParam String consumerId) {
//        return new ResponseEntity<>(shopService.returnProduct(returnPostRequest, consumerId), HttpStatus.OK);
//    }
}

package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class ShopController {

    @Autowired
    private ShopService shopService;

    @PostMapping("/buy")
    public ResponseEntity<Object> buyProduct(@RequestBody Object purchasePostRequest, @RequestParam String consumerId) {
        return new ResponseEntity<>(shopService.buyProduct(purchasePostRequest, consumerId), HttpStatus.OK);
    }

    @PostMapping("/return")
    public ResponseEntity<Object> returnProduct(@RequestBody Object returnPostRequest, @RequestParam String consumerId) {
        return new ResponseEntity<>(shopService.returnProduct(returnPostRequest, consumerId), HttpStatus.OK);
    }
}

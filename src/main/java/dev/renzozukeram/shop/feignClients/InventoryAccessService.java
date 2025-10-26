package dev.renzozukeram.shop.feignClients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Component
@FeignClient(name = "inventory")
public interface InventoryAccessService {

    @GetMapping("/product")
    Flux<Object> getAllProducts();

    @GetMapping("/product/id_list")
    Flux<Object> getProductsByIdList(@RequestParam List<UUID> idList);

    @GetMapping("/view")
    Flux<Object> getViewsByConsumerId(@RequestParam UUID consumerId);

    @GetMapping("/purchase")
    Flux<Object> getPurchasesByConsumerId(@RequestParam UUID consumerId);

    @PostMapping("/purchase")
    Mono<Object> createPurchase(@RequestBody Object purchasePostRequest);

    @GetMapping("/return")
    Flux<Object> getReturnsByConsumerId(@RequestParam UUID consumerId);

    @PostMapping("/return")
    Mono<Object> createReturn(@RequestBody Object returnPostRequest);
}

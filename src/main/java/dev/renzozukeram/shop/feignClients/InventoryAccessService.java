package dev.renzozukeram.shop.feignClients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Component
@FeignClient(name = "inventory")
public interface InventoryAccessService {

    @GetMapping("/product")
    List<Object> getAllProducts();

    @GetMapping("/product/id_list")
    List<Object> getProductsByIdList(@RequestParam List<String> idList);

    @GetMapping("/consumer/{id}")
    Object getConsumerById(@PathVariable String id);

    @GetMapping("/view")
    List<Object> getViewsByConsumerId(@RequestParam String consumerId);

    @GetMapping("/purchase")
    List<Object> getPurchasesByConsumerId(@RequestParam String consumerId);

    @PostMapping("/purchase")
    Object createPurchase(@RequestBody Object purchasePostRequest, @RequestParam String consumerId);

    @GetMapping("/return")
    List<Object> getReturnsByConsumerId(@RequestParam String consumerId);

    @PostMapping("/return")
    Object createReturn(@RequestBody Object returnPostRequest, @RequestParam String consumerId);
}

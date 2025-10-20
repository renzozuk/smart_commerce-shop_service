package dev.renzozukeram.shop.feignClients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Component
@FeignClient(name = "inventory")
public interface InventoryAccessService {

    @GetMapping("/product")
    List<Object> getAllProducts();

    @GetMapping("/product/id_list")
    List<Object> getProductsByIdList(@RequestParam List<String> idList);

    @GetMapping("/view")
    List<Object> getViewsByConsumerId(@RequestParam String consumerId);

    @GetMapping("/purchase")
    List<Object> getPurchasesByConsumerId(@RequestParam String consumerId);

    @GetMapping("/return")
    List<Object> getReturnsByConsumerId(@RequestParam String consumerId);
}

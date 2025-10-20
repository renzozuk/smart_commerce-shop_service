package dev.renzozukeram.shop.feignClients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Component
@FeignClient(name = "recommendation")
public interface RecommendationAccessService {

    @PostMapping("/chat")
    List<String> getRecommendedProductIdsForCustomer(@RequestBody Map<String, Object> requestBody);
}

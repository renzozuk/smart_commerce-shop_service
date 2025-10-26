package dev.renzozukeram.shop.feignClients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;

import java.util.Map;

@Component
@FeignClient(name = "recommendation")
public interface RecommendationAccessService {

    @PostMapping("/chat")
    Flux<String> getRecommendedProductIdsForCustomer(@RequestBody Map<String, Object> requestBody);
}

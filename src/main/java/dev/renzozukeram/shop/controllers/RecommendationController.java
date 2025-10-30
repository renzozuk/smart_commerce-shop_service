package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.UUID;

@RestController
@RequestMapping("/recommendation")
@EnableCaching
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping
    public Flux<Object> recommendation(@RequestParam UUID consumerId) {
        return recommendationService.recommendation(consumerId);
    }
}

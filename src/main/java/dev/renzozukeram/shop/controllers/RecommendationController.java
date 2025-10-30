package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Controller
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @QueryMapping
    public Flux<Object> recommendation(@Argument UUID consumerId) {
        return recommendationService.recommendation(consumerId);
    }
}

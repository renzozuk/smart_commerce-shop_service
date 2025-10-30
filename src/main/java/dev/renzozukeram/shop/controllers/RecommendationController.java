package dev.renzozukeram.shop.controllers;

import dev.renzozukeram.shop.services.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@EnableCaching
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @QueryMapping
    public List<Object> recommendation(@Argument String consumerId) {
        return recommendationService.recommendation(consumerId);
    }
}

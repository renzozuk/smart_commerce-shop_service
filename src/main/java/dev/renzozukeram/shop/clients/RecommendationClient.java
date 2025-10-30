package dev.renzozukeram.shop.clients;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.UUID;

@Service
public class RecommendationClient {

    private final HttpGraphQlClient graphQlClient;
    private final ObjectMapper objectMapper;

    public record PromptInput(
            Object userInfo,
            List<Object> userViews,
            List<Object> userPurchases,
            List<Object> userReturns,
            List<Object> products
    ) {}

    private record GraphQlPayload(
            String userInfo,
            String userViews,
            String userPurchases,
            String userReturns,
            String products
    ) {}

    @Autowired
    public RecommendationClient(
            @Qualifier("recommendationGraphQlClient") HttpGraphQlClient graphQlClient,
            ObjectMapper objectMapper // Injete-o
    ) {
        this.graphQlClient = graphQlClient;
        this.objectMapper = objectMapper;
    }

    public Flux<UUID> getRecommendedProductIdsForCustomer(PromptInput promptInput) {

        try {
            GraphQlPayload payload = new GraphQlPayload(
                    objectMapper.writeValueAsString(promptInput.userInfo()),
                    objectMapper.writeValueAsString(promptInput.userViews()),
                    objectMapper.writeValueAsString(promptInput.userPurchases()),
                    objectMapper.writeValueAsString(promptInput.userReturns()),
                    objectMapper.writeValueAsString(promptInput.products())
            );

            String query = """
                mutation Prompt($input: PromptInput!) {
                    prompt(input: $input)
                }
                """;

            return graphQlClient.document(query)
                    .variable("input", payload)
                    .retrieve("prompt")
                    .toEntityList(UUID.class)
                    .flatMapMany(Flux::fromIterable);

        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            throw new RuntimeException("Erro ao serializar campos do input para JSON string", e);
        }
    }
}

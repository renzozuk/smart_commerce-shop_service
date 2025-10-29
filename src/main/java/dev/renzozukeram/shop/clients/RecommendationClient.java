package dev.renzozukeram.shop.clients;

import com.fasterxml.jackson.databind.ObjectMapper; // Importar
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationClient {

    private final HttpGraphQlClient graphQlClient;
    private final ObjectMapper objectMapper; // Mantenha o ObjectMapper injetado

    // Este é o record que SEU MÉTODO recebe (com objetos complexos)
    public record PromptInput(
            Object userInfo,
            List<Object> userViews,
            List<Object> userPurchases,
            List<Object> userReturns,
            List<Object> products
    ) {}

    // Este é o record que SERÁ ENVIADO (alinhado com o Schema GraphQL)
    // Note que todos os campos são String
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

    public List<String> getRecommendedProductIdsForCustomer(PromptInput promptInput) {

        try {
            // 1. TRANSFORMAÇÃO: Serializar cada campo do PromptInput para uma String JSON
            GraphQlPayload payload = new GraphQlPayload(
                    objectMapper.writeValueAsString(promptInput.userInfo()),
                    objectMapper.writeValueAsString(promptInput.userViews()),
                    objectMapper.writeValueAsString(promptInput.userPurchases()),
                    objectMapper.writeValueAsString(promptInput.userReturns()),
                    objectMapper.writeValueAsString(promptInput.products())
            );

            // 2. A query espera o Input Type "PromptInput!" (que é um objeto)
            String query = """
                mutation Prompt($input: PromptInput!) {
                    prompt(input: $input)
                }
                """;

            // 3. Envie o NOVO payload (o objeto que contém apenas Strings)
            //    O Spring vai serializar "payload" para:
            //    { "userInfo": "{\"id\":...}", "userViews": "[...]", ... }
            //    Isso bate 100% com o schema do servidor.
            return graphQlClient.document(query)
                    .variable("input", payload)
                    .retrieveSync("prompt")
                    .toEntityList(String.class);

        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            throw new RuntimeException("Erro ao serializar campos do input para JSON string", e);
        }
    }
}

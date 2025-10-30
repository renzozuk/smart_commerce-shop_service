package dev.renzozukeram.shop.clients;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Service
public class InventoryClient {

    private final HttpGraphQlClient graphQlClient;

    @Autowired
    public InventoryClient(@Qualifier("inventoryGraphQlClient") HttpGraphQlClient graphQlClient) {
        this.graphQlClient = graphQlClient;
    }

    public Flux<Object> getAllProducts() {

        String query = """
                query GetProducts {
                    getProducts {
                        id
                        name
                        description
                        price
                    }
                }
                """;

        return graphQlClient.document(query)
                .retrieve("getProducts")
                .toEntityList(Object.class)
                .flatMapMany(Flux::fromIterable);
    }

    public Flux<Object> getAllProductsByIdList(List<UUID> idList) {
        String query = """
        query GetProductsByIdList($idListVar: [ID!]!) { 
            getProductsByIdList(idList: $idListVar) {
                id
                name
                description
                price
            }
        }
        """;

        return graphQlClient.document(query)
                .variable("idListVar", idList)
                .retrieve("getProductsByIdList")
                .toEntityList(Object.class)
                .flatMapMany(Flux::fromIterable);
    }

    public Mono<Object> getConsumerById(UUID id) {

        String query = """
        query GetConsumer($idVar: ID!) {
            getConsumer(id: $idVar) {
                id
                name
                dateOfBirth
                gender
                countryCode
            }
        }
        """;

        return graphQlClient.document(query)
                .variable("idVar", id)
                .retrieve("getConsumer")
                .toEntity(Object.class);
    }

    public Flux<Object> getViewsByConsumerId(UUID consumerId) {

        String query = """
                query GetViews($consumerId: ID!) {
                    getViews(consumerId: $consumerId) {
                        id
                        instant
                        product {
                            id
                            name
                            description
                            price
                        }
                    }
                }
                """;

        return graphQlClient.document(query)
                .variable("consumerId", consumerId)
                .retrieve("getViews")
                .toEntityList(Object.class)
                .flatMapMany(Flux::fromIterable);
    }

    public Flux<Object> getPurchasesByConsumerId(UUID consumerId) {

        String query = """
                query GetPurchases($consumerId: ID!) {
                    getPurchases(consumerId: $consumerId) {
                        id
                        instant
                        units {
                            id
                            referenceNumber
                            status
                            product {
                                id
                                name
                                description
                                price
                            }
                        }
                    }
                }
                """;

        return graphQlClient.document(query)
                .variable("consumerId", consumerId)
                .retrieve("getPurchases")
                .toEntityList(Object.class)
                .flatMapMany(Flux::fromIterable);
    }

    public Flux<Object> getReturnsByConsumerId(UUID consumerId) {

        String query = """
                query GetReturns($consumerId: ID!) {
                    getReturns(consumerId: $consumerId) {
                        id
                        reason
                        instant
                        units {
                            id
                            referenceNumber
                            status
                            product {
                                id
                                name
                                description
                                price
                            }
                        }
                    }
                }
                """;

        return graphQlClient.document(query)
                .variable("consumerId", consumerId)
                .retrieve("getReturns")
                .toEntityList(Object.class)
                .flatMapMany(Flux::fromIterable);
    }
}

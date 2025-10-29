package dev.renzozukeram.shop.clients;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryClient {

    private final HttpGraphQlClient graphQlClient;

    @Autowired
    public InventoryClient(@Qualifier("inventoryGraphQlClient") HttpGraphQlClient graphQlClient) {
        this.graphQlClient = graphQlClient;
    }

    public List<Object> getAllProducts() {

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
                .retrieveSync("getProducts")
                .toEntityList(Object.class);
    }

    public List<Object> getAllProductsByIdList(List<String> idList) {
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
                .retrieveSync("getProductsByIdList")
                .toEntityList(Object.class);
    }

    public Object getConsumerById(String id) {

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
                .retrieveSync("getConsumer")
                .toEntity(Object.class);
    }

    public List<Object> getViewsByConsumerId(String consumerId) {

        String query = """
                query GetViews($consumerId: ID!) {
                    getViews(consumerId: $consumerId) {
                        id
                        productId
                        instant
                    }
                }
                """;

        return graphQlClient.document(query)
                .variable("consumerId", consumerId)
                .retrieveSync("getViews")
                .toEntityList(Object.class);
    }

    public List<Object> getPurchasesByConsumerId(String consumerId) {

        String query = """
                query GetPurchases($consumerId: ID!) {
                    getPurchases(consumerId: $consumerId) {
                        id
                        instant
                        units {
                            id
                            referenceNumber
                            productId
                            status
                        }
                    }
                }
                """;

        return graphQlClient.document(query)
                .variable("consumerId", consumerId)
                .retrieveSync("getPurchases")
                .toEntityList(Object.class);
    }

    public List<Object> getReturnsByConsumerId(String consumerId) {

        String query = """
                query GetReturns($consumerId: ID!) {
                    getReturns(consumerId: $consumerId) {
                        id
                        reason
                        instant
                        units {
                            id
                            referenceNumber
                            productId
                            status
                        }
                    }
                }
                """;

        return graphQlClient.document(query)
                .variable("consumerId", consumerId)
                .retrieveSync("getReturns")
                .toEntityList(Object.class);
    }
}

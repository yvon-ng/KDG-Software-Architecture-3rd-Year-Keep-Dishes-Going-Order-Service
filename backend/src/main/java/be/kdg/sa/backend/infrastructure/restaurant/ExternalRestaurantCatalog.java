package be.kdg.sa.backend.infrastructure.restaurant;


import be.kdg.sa.backend.domain.restaurant.Restaurant;
import be.kdg.sa.backend.domain.restaurant.RestaurantCatalog;
import be.kdg.sa.backend.config.KeycloakTokenProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.*;

@Component
public class ExternalRestaurantCatalog implements RestaurantCatalog {
    private final RestClient restClient;
    private final KeycloakTokenProvider tokenProvider;

    public ExternalRestaurantCatalog(@Qualifier("restaurantCatalogApi") RestClient restClient, KeycloakTokenProvider tokenProvider) {
        this.restClient = restClient;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        try {
            String token = tokenProvider.getAccessToken();

            Restaurant[] response = restClient
                    .get()
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .body(Restaurant[].class);
            return response != null ? Arrays.asList(response) : Collections.emptyList() ;
        }catch (Exception e){
            throw new RuntimeException("Error retrieving restaurants from external catalog", e);
        }
    }
}

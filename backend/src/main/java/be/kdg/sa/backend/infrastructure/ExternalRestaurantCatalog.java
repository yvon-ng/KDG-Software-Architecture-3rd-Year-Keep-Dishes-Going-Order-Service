package be.kdg.sa.backend.infrastructure;


import be.kdg.sa.backend.domain.restaurant.Restaurant;
import be.kdg.sa.backend.domain.restaurant.RestaurantCatalog;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.*;

@Component
public class ExternalRestaurantCatalog implements RestaurantCatalog {
    private final RestClient restClient;

    public ExternalRestaurantCatalog(@Qualifier("restaurantCatalogApi") RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        try {
            Restaurant[] response = restClient
                    .get()
                    .retrieve()
                    .body(Restaurant[].class);
            return response != null ? Arrays.asList(response) : Collections.emptyList() ;
        }catch (Exception e){
            throw new RuntimeException("Error retrieving restaurants from external catalog", e);
        }
    }
}

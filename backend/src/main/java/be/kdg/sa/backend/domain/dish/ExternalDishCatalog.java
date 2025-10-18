package be.kdg.sa.backend.domain.dish;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

@Component
public class ExternalDishCatalog implements DishCatalog {
    private final RestClient restClient;

    public ExternalDishCatalog(@Qualifier("dishCatalogApi") RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public Collection<Dish> getAllDishesByRestaurantId(UUID restaurantId) {
        try {
            Dish[] response = restClient
                    .get()
                    .uri("/restaurant/" + restaurantId)
                    .retrieve()
                    .body(Dish[].class);
            return response != null ? Arrays.asList(response) : Collections.emptyList() ;
        }catch (Exception e){
            throw new RuntimeException("Error retrieving dishes from external catalog", e);
        }
    }
}

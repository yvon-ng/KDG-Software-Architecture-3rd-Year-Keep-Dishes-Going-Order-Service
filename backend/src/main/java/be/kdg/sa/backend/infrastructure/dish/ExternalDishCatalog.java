package be.kdg.sa.backend.infrastructure.dish;


import be.kdg.sa.backend.domain.dish.Dish;
import be.kdg.sa.backend.domain.dish.DishCatalog;
import be.kdg.sa.backend.config.KeycloakTokenProvider;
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
    private final KeycloakTokenProvider tokenProvider;

    public ExternalDishCatalog(@Qualifier("dishCatalogApi") RestClient restClient, KeycloakTokenProvider tokenProvider) {
        this.restClient = restClient;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public Collection<Dish> getAllDishesByRestaurantId(UUID restaurantId) {
        try {
            String token = tokenProvider.getAccessToken();

            Dish[] response = restClient
                    .get()
                    .uri("/restaurant/" + restaurantId)
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .body(Dish[].class);
            return response != null ? Arrays.asList(response) : Collections.emptyList();
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving dishes from external catalog", e);
        }
    }

    @Override
    public Dish getDishByRestaurantIdAndName(UUID restaurantId, String dishName) {
        try {
            String token = tokenProvider.getAccessToken();

            Dish response = restClient
                    .get()
                    .uri("/restaurant/" + restaurantId + "/" + dishName)
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .body(Dish.class);

            if (response == null) {
                throw new RuntimeException("Dish not found");
            }
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving dish from external catalog", e);
        }
    }
}

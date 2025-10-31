package be.kdg.sa.backend.infrastructure.menu;


import be.kdg.sa.backend.domain.menu.Dish;
import be.kdg.sa.backend.domain.menu.MenuCatalog;
import be.kdg.sa.backend.config.KeycloakTokenProvider;
import be.kdg.sa.backend.domain.menu.Menu;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

@Component
public class ExternalMenuCatalog implements MenuCatalog {
    private final RestClient restClient;
    private final KeycloakTokenProvider tokenProvider;

    public ExternalMenuCatalog(@Qualifier("menuCatalogApi") RestClient restClient, KeycloakTokenProvider tokenProvider) {
        this.restClient = restClient;
        this.tokenProvider = tokenProvider;
    }

    @Override
    public Collection<Menu> getAllMenusByRestaurantId(UUID restaurantId) {
        try {
            String token = tokenProvider.getAccessToken();

            Menu[] response = restClient
                    .get()
                    .uri("/restaurant/" + restaurantId)
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .body(Menu[].class);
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

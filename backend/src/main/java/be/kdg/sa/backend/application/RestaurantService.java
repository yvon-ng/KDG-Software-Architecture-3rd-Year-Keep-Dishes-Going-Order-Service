package be.kdg.sa.backend.application;

import be.kdg.sa.backend.infrastructure.restaurant.ExternalRestaurantCatalog;
import be.kdg.sa.backend.domain.restaurant.Restaurant;
import org.springframework.stereotype.Service;

import java.util.List;
//import org.springframework.transaction.annotation.Transactional;


@Service
//@Transactional
public class RestaurantService {
    private final ExternalRestaurantCatalog externalRestaurantCatalog;

    public RestaurantService(final ExternalRestaurantCatalog externalRestaurantCatalog) {
        this.externalRestaurantCatalog = externalRestaurantCatalog;
    }

    public List<Restaurant> getAllRestaurants() {
        return externalRestaurantCatalog.getAllRestaurants();
    }

}

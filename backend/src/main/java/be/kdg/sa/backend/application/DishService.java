package be.kdg.sa.backend.application;

import be.kdg.sa.backend.domain.dish.Dish;
import be.kdg.sa.backend.infrastructure.dish.ExternalDishCatalog;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.UUID;

@Service
public class DishService {
    private final ExternalDishCatalog externalDishCatalog;

    public DishService(final ExternalDishCatalog externalDishCatalog) {
        this.externalDishCatalog = externalDishCatalog;
    }

    public Collection<Dish> getDishesByRestaurantId(UUID restaurantId) {
        return externalDishCatalog.getAllDishesByRestaurantId(restaurantId);
    }

    public Dish getDishByRestaurantIdAndName(UUID restaurantId, String dishName) {
        return externalDishCatalog.getDishByRestaurantIdAndName(restaurantId, dishName);
    }
}

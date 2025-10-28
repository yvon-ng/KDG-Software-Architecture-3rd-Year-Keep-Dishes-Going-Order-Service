package be.kdg.sa.backend.domain.dish;


import java.util.Collection;
import java.util.UUID;

public interface DishCatalog {
    Collection<Dish> getAllDishesByRestaurantId(UUID restaurantId);

    Dish getDishByRestaurantIdAndName(UUID restaurantId, String dishName);
}

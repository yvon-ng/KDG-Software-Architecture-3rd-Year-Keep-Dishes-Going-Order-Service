package be.kdg.sa.backend.domain.menu;


import java.util.Collection;
import java.util.UUID;

public interface MenuCatalog {
    Collection<Menu> getAllMenusByRestaurantId(UUID restaurantId);

    Dish getDishByRestaurantIdAndName(UUID restaurantId, String dishName);
}

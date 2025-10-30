package be.kdg.sa.backend.application;

import be.kdg.sa.backend.domain.menu.Dish;
import be.kdg.sa.backend.domain.menu.Menu;
import be.kdg.sa.backend.infrastructure.dish.ExternalMenuCatalog;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.UUID;

@Service
public class MenuService {
    private final ExternalMenuCatalog externalDishCatalog;

    public MenuService(final ExternalMenuCatalog externalDishCatalog) {
        this.externalDishCatalog = externalDishCatalog;
    }

    public Collection<Menu> getMenusByRestaurantId(UUID restaurantId) {
        return externalDishCatalog.getAllMenusByRestaurantId(restaurantId);
    }

    public Dish getDishByRestaurantIdAndName(UUID restaurantId, String dishName) {
        return externalDishCatalog.getDishByRestaurantIdAndName(restaurantId, dishName);
    }
}

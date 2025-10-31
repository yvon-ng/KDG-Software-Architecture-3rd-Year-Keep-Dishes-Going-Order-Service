package be.kdg.sa.backend.application;

import be.kdg.sa.backend.domain.menu.Dish;
import be.kdg.sa.backend.domain.menu.Menu;
import be.kdg.sa.backend.infrastructure.menu.ExternalMenuCatalog;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.UUID;

@Service
public class MenuService {
    private final ExternalMenuCatalog externalMenuCatalog;

    public MenuService(final ExternalMenuCatalog externalMenuCatalog) {
        this.externalMenuCatalog = externalMenuCatalog;
    }

    public Collection<Menu> getMenusByRestaurantId(UUID restaurantId) {
        return externalMenuCatalog.getAllMenusByRestaurantId(restaurantId);
    }

    public Dish getDishByRestaurantIdAndName(UUID restaurantId, String dishName) {
        return externalMenuCatalog.getDishByRestaurantIdAndName(restaurantId, dishName);
    }
}

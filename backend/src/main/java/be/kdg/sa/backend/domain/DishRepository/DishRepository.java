package be.kdg.sa.backend.domain.DishRepository;

import be.kdg.sa.backend.domain.Dish.Dish;

import java.util.Collection;

public interface DishRepository {
    Collection<Dish> getAllDishes();
}

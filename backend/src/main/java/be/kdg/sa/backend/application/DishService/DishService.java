package be.kdg.sa.backend.application.DishService;

import be.kdg.sa.backend.domain.Dish.Dish;
import be.kdg.sa.backend.domain.DishRepository.DishRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class DishService {
    private DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    public Collection<Dish> getAllDishes() {
        return dishRepository.getAllDishes();
    }
}

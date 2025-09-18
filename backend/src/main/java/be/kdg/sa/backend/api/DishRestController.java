package be.kdg.sa.backend.api;

import be.kdg.sa.backend.application.DishService.DishService;
import be.kdg.sa.backend.domain.Dish.Dish;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/api/dishes")
//@CrossOrigin(originPatterns = "http://localhost:[*]")
public class DishRestController {
    private DishService dishService;

    public DishRestController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping( {"", "/"})
    public Collection<Dish> getAllDishes() {
        return dishService.getAllDishes();
    }


}

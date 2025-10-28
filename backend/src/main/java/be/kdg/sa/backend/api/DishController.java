package be.kdg.sa.backend.api;

import be.kdg.sa.backend.application.DishService;
import be.kdg.sa.backend.domain.dish.Dish;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/dishes")
public class DishController {
    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/restaurant/{id}")
    public ResponseEntity<Collection<Dish>> getDishesByRestaurantId(@PathVariable UUID id){
        return ResponseEntity.ok(dishService.getDishesByRestaurantId(id));
    }

    @GetMapping("/restaurant/{id}/{name}")
    public ResponseEntity<Dish> getDishByRestaurantIdAndName(@PathVariable UUID id, @PathVariable String name){
        return ResponseEntity.ok(dishService.getDishByRestaurantIdAndName(id, name));
    }
}
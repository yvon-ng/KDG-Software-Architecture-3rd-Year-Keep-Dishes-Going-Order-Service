package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.application.BasketService;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.dish.Dish;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/basket")
public class BasketController{
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @PostMapping
    public void addBasket(@RequestParam UUID restaurantId, @RequestParam UUID guestId){
        basketService.addBasket(guestId, restaurantId);  //TODO link to logged-in costumer instead of guest
    }

    @PostMapping("/items")
    public void addToBasket(@RequestBody AddToBasketDto dto){ //TODO IMPLEMENT GETDISHES in resto app
         basketService.addToBasket(dto.basketId(), /*dto.customerId(),*/ dto.restaurantId(), dto.dishName(), dto.quantity());
    }
}

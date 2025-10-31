package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.application.BasketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/basket")
public class BasketController{
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @PostMapping
    public void addBasket(@RequestParam UUID restaurantId, @RequestParam UUID guestId, @RequestBody List<AddToBasketDto> dishes){
        basketService.addBasket(guestId, restaurantId, dishes);  //TODO link to logged-in costumer instead of guest
    }

//    @PostMapping("/items")
//    public void addToBasket(@RequestBody AddToBasketDto dto){ //TODO IMPLEMENT GETDISHES in resto app
//         basketService.addToBasket(dto.basketId(), /*dto.customerId(),*/ dto.restaurantId(), dto.dishName(), dto.quantity());
//    }
}

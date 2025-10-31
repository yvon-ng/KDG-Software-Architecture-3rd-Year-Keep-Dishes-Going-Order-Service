package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.application.BasketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/baskets")
public class BasketController{
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @PostMapping
    public ResponseEntity<BasketDto> addBasket(@RequestParam UUID customerId, @RequestParam UUID restaurantId, @RequestBody List<OrderedDishDto> dishes){
        BasketDto basketDto = basketService.addBasket(customerId, restaurantId, dishes);  //TODO link to logged-in costumer instead of guest
        return ResponseEntity.ok(basketDto);
    }

//    @PostMapping("/items")
//    public void addToBasket(@RequestBody AddToBasketDto dto){ //TODO IMPLEMENT GETDISHES in resto app
//         basketService.addToBasket(dto.basketId(), /*dto.customerId(),*/ dto.restaurantId(), dto.dishName(), dto.quantity());
//    }

    @GetMapping("/{customerId}/{restaurantId}")
    public ResponseEntity<BasketDto> getBasket(@PathVariable UUID customerId, @PathVariable UUID restaurantId){
        BasketDto basketDto = BasketDto.fromDomain(basketService.getBasketByUserAndRestaurant(customerId, restaurantId));
        return ResponseEntity.ok(basketDto);
    }
}

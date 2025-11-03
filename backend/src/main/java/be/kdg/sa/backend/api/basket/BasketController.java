package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.api.order.OrderedDishDto;
import be.kdg.sa.backend.application.BasketService;
import be.kdg.sa.backend.domain.basket.Basket;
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
    public ResponseEntity<Basket> addBasket(@RequestParam UUID customerId, @RequestParam UUID restaurantId, @RequestBody List<OrderedDishDto> dishes){
        Basket basket = basketService.addBasket(customerId, restaurantId, dishes);  //TODO link to logged-in costumer instead of guest
        return ResponseEntity.ok(basket);
    }

    @GetMapping("/{customerId}/{restaurantId}")
    public ResponseEntity<BasketDto> getBasket(@PathVariable UUID customerId, @PathVariable UUID restaurantId){
        BasketDto basketDto = basketService.getBasketByUserAndRestaurant(customerId, restaurantId);
        return ResponseEntity.ok(basketDto);
    }

    @DeleteMapping("/{customerId}/{restaurantId}")
    public ResponseEntity<Void> deleteBasket(@PathVariable UUID customerId, @PathVariable UUID restaurantId){
        basketService.deleteBasket(customerId, restaurantId);
        return ResponseEntity.noContent().build();
    }

}

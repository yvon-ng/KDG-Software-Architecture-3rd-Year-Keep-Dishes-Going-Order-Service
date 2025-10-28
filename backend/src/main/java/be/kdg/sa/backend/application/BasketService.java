package be.kdg.sa.backend.application;

import be.kdg.sa.backend.NotFoundException;
import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.basket.BasketRepository;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.dish.Dish;
import be.kdg.sa.backend.infrastructure.dish.ExternalDishCatalog;
import be.kdg.sa.backend.domain.order.OrderedDish;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BasketService {
    private final BasketRepository basketRepository;
    private final DishService dishService;

    public BasketService(BasketRepository basketRepository, ExternalDishCatalog externalDishCatalog, DishService dishService) {
        this.basketRepository = basketRepository;
        this.dishService = dishService;
    }

    public void addBasket(UUID guestId, UUID restaurantId) {
        CustomerId customerId = new CustomerId(guestId);
        BasketId basketId = new BasketId(UUID.randomUUID());
        Basket basket = new Basket(basketId, customerId, restaurantId);
        basketRepository.addBasket(basket);
    }

    public void addToBasket(UUID id, /*UUID customerId,*/ UUID restaurantId, String dishName, int quantity) {
        BasketId basketId = new BasketId(id);
//        CustomerId customerIdEntity = new CustomerId(customerId);
        Dish dish = dishService.getDishByRestaurantIdAndName(restaurantId, dishName);
        OrderedDish orderedDish = new OrderedDish(dish.getName(), quantity);
        Basket basket = basketRepository.getBasket(basketId).orElseThrow(() -> new NotFoundException("Basket Not Found with id: " + basketId));
        basket.addItem(orderedDish);
        basketRepository.save(basket);
    }
}

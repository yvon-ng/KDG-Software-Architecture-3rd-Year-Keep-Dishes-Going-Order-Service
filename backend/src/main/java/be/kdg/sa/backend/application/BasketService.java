package be.kdg.sa.backend.application;

import be.kdg.sa.backend.NotFoundException;
import be.kdg.sa.backend.api.basket.BasketDto;
import be.kdg.sa.backend.api.basket.OrderedDishDto;
import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.basket.BasketRepository;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.infrastructure.menu.ExternalMenuCatalog;
import be.kdg.sa.backend.domain.order.OrderedDish;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BasketService {
    private final BasketRepository basketRepository;
    private final MenuService menuService;

    public BasketService(BasketRepository basketRepository, ExternalMenuCatalog externalMenuCatalog, MenuService menuService) {
        this.basketRepository = basketRepository;
        this.menuService = menuService;
    }

    public BasketDto addBasket(UUID customerId, UUID restaurantId, List<OrderedDishDto> dishes) { //TODO check if prices are still the same
        CustomerId customerIdEntity = new CustomerId(customerId);
        BasketId basketId = new BasketId(UUID.randomUUID());
        Basket basket = new Basket(basketId, customerIdEntity, restaurantId, dishes
                .stream()
                .map(dto -> new OrderedDish(dto.dishName(), dto.quantity(), dto.price()))
                .toList());
        return BasketDto.fromDomain(basketRepository.addBasket(basket));
    }

    public Basket getBasketByUserAndRestaurant(UUID customerId, UUID restaurantId) {
        CustomerId customerIdEntity = new CustomerId(customerId);
        return basketRepository.getBasketByUserAndRestaurantBasket(customerIdEntity, restaurantId)
                .orElseThrow(() -> new NotFoundException("Basket not found with customerId: '" + customerId + "' and restaurantId: " + restaurantId));
    }

//    public void addToBasket(UUID id, /*UUID customerId,*/ UUID restaurantId, String dishName, int quantity, BigDecimal price) {
//        BasketId basketId = new BasketId(id);
////        CustomerId customerIdEntity = new CustomerId(customerId);
//        Dish dish = menuService.getDishByRestaurantIdAndName(restaurantId, dishName);
//        OrderedDish orderedDish = new OrderedDish(dish.getName(), quantity, price);
//        Basket basket = basketRepository.getBasket(basketId).orElseThrow(() -> new NotFoundException("Basket Not Found with id: " + basketId));
//        basket.addItem(orderedDish);
//        basketRepository.save(basket);
//    }
}

package be.kdg.sa.backend.application;

import be.kdg.sa.backend.NotFoundException;
import be.kdg.sa.backend.api.basket.BasketDto;
import be.kdg.sa.backend.api.order.OrderedDishDto;
import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.basket.BasketRepository;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.menu.Dish;
import be.kdg.sa.backend.domain.menu.Menu;
import be.kdg.sa.backend.infrastructure.menu.ExternalMenuCatalog;
import be.kdg.sa.backend.domain.order.OrderedDish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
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

    public Basket addBasket(UUID customerId, UUID restaurantId, List<OrderedDishDto> dishes) {
        CustomerId customerIdEntity = new CustomerId(customerId);
        BasketId basketId = new BasketId(UUID.randomUUID());
        Basket basket = new Basket(basketId, customerIdEntity, restaurantId, dishes
                .stream()
                .map(dto -> new OrderedDish(dto.dishName(), dto.quantity(), dto.oldPrice()))
                .toList());
        return basketRepository.addBasket(basket);
    }

    public BasketDto getBasketByUserAndRestaurant(UUID customerId, UUID restaurantId) {
        CustomerId customerIdEntity = new CustomerId(customerId); //TODO check if prices are still correct
        Basket basket = basketRepository.getBasketByUserAndRestaurantBasket(customerIdEntity, restaurantId)
                .orElseThrow(() -> new NotFoundException("Basket not found with customerId: '" + customerId + "' and restaurantId: " + restaurantId));

        //check for price difference
        //map dishes from basket to dto with old price and current price the same
        List<OrderedDishDto> oldOrderedDishesDto = new ArrayList<>();
        for (OrderedDish orderedDish : basket.getBasketItems()) {
            oldOrderedDishesDto.add(new OrderedDishDto(
                    orderedDish.getDishName(),
                    orderedDish.getQuantity(),
                    orderedDish.getPrice(),
                    orderedDish.getPrice()
            ));
        }

        Collection<Menu> menus = menuService.getMenusByRestaurantId(restaurantId);

        List<OrderedDishDto> updatedOrderedDishes = checkPrice(oldOrderedDishesDto, menus);
        return new BasketDto(updatedOrderedDishes);
    }

    private List<OrderedDishDto> checkPrice(List<OrderedDishDto> oldOrderedDishesDto, Collection<Menu> menus){
        List<OrderedDishDto> updatedOrderedDishes = new ArrayList<>();
        for (Menu menu : menus) {
            for (Dish dish : menu.getDishes()) {
                for (OrderedDishDto orderedDish : oldOrderedDishesDto) {
                    if (orderedDish.dishName().equals(dish.getName())){
                        if (orderedDish.oldPrice().compareTo(dish.getPrice()) != 0){
                            updatedOrderedDishes.add(new OrderedDishDto(orderedDish.dishName(), orderedDish.quantity(), orderedDish.oldPrice() ,dish.getPrice()));
                        }else{
                            updatedOrderedDishes.add(orderedDish);
                        }
                    }
                }
            }
        }
        return updatedOrderedDishes;
    }

    public void deleteBasket(UUID customerId, UUID restaurantId) {
        CustomerId customerIdEntity = new CustomerId(customerId);
        Basket basket = basketRepository.getBasketByUserAndRestaurantBasket(customerIdEntity, restaurantId)
                .orElseThrow(() -> new NotFoundException("Basket not found with customerId: '" + customerId + "' and restaurantId: " + restaurantId));
        basketRepository.deleteBasket(basket.getId());
    }

    public Basket getBasketByOrderedDishesAndCustomer(UUID id, List<OrderedDish> orderedDishes) {
        CustomerId customerId = new CustomerId(id);
        return basketRepository.getBasketByOrderedDishesAndCustomer(customerId, orderedDishes).orElseThrow(() -> new NotFoundException("Basket not found with customerId: '" + id + "' and orderedDishes: " + orderedDishes));
    }
}

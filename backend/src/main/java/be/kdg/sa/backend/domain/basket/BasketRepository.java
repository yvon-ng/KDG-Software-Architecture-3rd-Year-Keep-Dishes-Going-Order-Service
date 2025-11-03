package be.kdg.sa.backend.domain.basket;

import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.OrderedDish;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BasketRepository {
    Basket addBasket(Basket basket);

    Optional<Basket> getBasket(BasketId basketId);

    void save(Basket basket);

    Optional<Basket> getBasketByUserAndRestaurantBasket(CustomerId customerIdEntity, UUID restaurantId);

    void deleteBasket(BasketId basketId);

    Optional<Basket> getBasketByOrderedDishesAndCustomer(CustomerId customerId, List<OrderedDish> orderedDishes);
}

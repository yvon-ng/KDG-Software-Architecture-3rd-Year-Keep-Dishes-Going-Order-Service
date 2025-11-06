package be.kdg.sa.backend.domain.basket;

import be.kdg.sa.backend.domain.costumer.CustomerId;
import java.util.Optional;
import java.util.UUID;

public interface BasketRepository {
    Basket addBasket(Basket basket);

    Optional<Basket> getBasket(BasketId basketId);

    void save(Basket basket);

    Optional<Basket> getBasketByUserAndRestaurantBasket(CustomerId customerIdEntity, UUID restaurantId);

    void deleteBasket(BasketId basketId);

    Optional<Basket> getBasketByCustomerAndRestaurant(CustomerId customerId, UUID restaurantId);
}

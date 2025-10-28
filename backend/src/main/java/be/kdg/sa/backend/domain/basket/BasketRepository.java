package be.kdg.sa.backend.domain.basket;

import java.util.Optional;

public interface BasketRepository {
    void addBasket(Basket basket);

    Optional<Basket> getBasket(BasketId basketId);

    void save(Basket basket);
}

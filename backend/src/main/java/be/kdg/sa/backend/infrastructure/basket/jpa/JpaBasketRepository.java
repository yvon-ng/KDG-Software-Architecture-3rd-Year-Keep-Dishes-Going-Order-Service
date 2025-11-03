package be.kdg.sa.backend.infrastructure.basket.jpa;

import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.OrderedDish;
import be.kdg.sa.backend.infrastructure.order.jpa.JpaOrderedDish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JpaBasketRepository extends JpaRepository<JpaBasketEntity, UUID> {
    Optional<JpaBasketEntity> findByCustomerIdAndRestaurantId(UUID id, UUID restaurantId);

    Optional<JpaBasketEntity> findByCustomerIdAndBasketItems(UUID customerId, List<JpaOrderedDish> basketItems);
}

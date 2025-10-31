package be.kdg.sa.backend.infrastructure.basket.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaBasketRepository extends JpaRepository<JpaBasketEntity, UUID> {
    Optional<JpaBasketEntity> findByCustomerIdAndRestaurantId(UUID id, UUID restaurantId);
}

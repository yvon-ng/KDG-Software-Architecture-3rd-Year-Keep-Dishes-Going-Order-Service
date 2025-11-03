package be.kdg.sa.backend.infrastructure.basket;

import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.basket.BasketRepository;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.OrderedDish;
import be.kdg.sa.backend.infrastructure.basket.jpa.JpaBasketEntity;
import be.kdg.sa.backend.infrastructure.basket.jpa.JpaBasketRepository;
import be.kdg.sa.backend.infrastructure.order.jpa.JpaOrderedDish;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DbBasketRepository implements BasketRepository {
    private final JpaBasketRepository jpaBasketRepository;

    public DbBasketRepository(JpaBasketRepository jpaBasketRepository) {
        this.jpaBasketRepository = jpaBasketRepository;
    }

    @Override
    public Basket addBasket(Basket basket) {
        JpaBasketEntity jpaBasketEntity = JpaBasketEntity.fromDomain(basket);
        jpaBasketRepository.save(jpaBasketEntity);
        return basket;
    }

    @Override
    public Optional<Basket> getBasket(BasketId basketId) {
        return jpaBasketRepository.findById(basketId.id()).map(JpaBasketEntity::toDomain);
    }

    @Override
    public void save(Basket basket) {
        JpaBasketEntity jpaBasketEntity = JpaBasketEntity.fromDomain(basket);
        jpaBasketRepository.save(jpaBasketEntity);
    }

    @Override
    public Optional<Basket> getBasketByUserAndRestaurantBasket(CustomerId customerId, UUID restaurantId) {
        return jpaBasketRepository.findByCustomerIdAndRestaurantId(customerId.id(), restaurantId).map(JpaBasketEntity::toDomain);
    }

    @Override
    public void deleteBasket(BasketId basketId) {
        jpaBasketRepository.deleteById(basketId.id());
    }

    @Override
    public Optional<Basket> getBasketByOrderedDishesAndCustomer(CustomerId customerId, List<OrderedDish> orderedDishes) {
        return jpaBasketRepository.findByCustomerIdAndBasketItems(customerId.id(), JpaOrderedDish.fromDomain(orderedDishes)).map(JpaBasketEntity::toDomain);
    }
}

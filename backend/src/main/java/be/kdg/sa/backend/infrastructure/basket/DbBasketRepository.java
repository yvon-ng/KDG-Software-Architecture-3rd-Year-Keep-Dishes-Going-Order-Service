package be.kdg.sa.backend.infrastructure.basket;

import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.basket.BasketRepository;
import be.kdg.sa.backend.infrastructure.basket.jpa.JpaBasketEntity;
import be.kdg.sa.backend.infrastructure.basket.jpa.JpaBasketRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DbBasketRepository implements BasketRepository {
    private final JpaBasketRepository jpaBasketRepository;

    public DbBasketRepository(JpaBasketRepository jpaBasketRepository) {
        this.jpaBasketRepository = jpaBasketRepository;
    }

    @Override
    public void addBasket(Basket basket) {
        JpaBasketEntity jpaBasketEntity = JpaBasketEntity.fromDomain(basket);
        jpaBasketRepository.save(jpaBasketEntity);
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
}

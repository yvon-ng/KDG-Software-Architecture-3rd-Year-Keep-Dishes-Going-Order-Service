package be.kdg.sa.backend.infrastructure.basket.jpa;

import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.infrastructure.order.jpa.JpaOrderedDish;
import jakarta.persistence.*;
import lombok.Getter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "baskets")
@AggregateRoot
public class JpaBasketEntity {
    @Id
    private UUID id;
    @Getter
    private UUID customerId;
    private UUID restaurantId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "basket_items",
            joinColumns = @JoinColumn(name = "basket_id")
    )
    private List<JpaOrderedDish> basketItems;

    protected JpaBasketEntity() {
    }

    public JpaBasketEntity(UUID id, UUID customerId, UUID restaurantId, List<JpaOrderedDish> basketItems) {
        this.id = id;
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.basketItems = basketItems;
    }

    public Basket toDomain() {
        return new Basket(
                new BasketId(id),
                new CustomerId(customerId),
                restaurantId,
                basketItems.stream().map(JpaOrderedDish::toDomain).toList());
    }

    public static JpaBasketEntity fromDomain(Basket basket) {
        return new JpaBasketEntity(
                basket.getId().id(),
                basket.getCustomerId().id(),
                basket.getRestaurantId(),
                JpaOrderedDish.fromDomain(basket.getBasketItems())
        );
    }
}

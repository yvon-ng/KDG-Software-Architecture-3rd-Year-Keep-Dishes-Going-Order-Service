package be.kdg.sa.backend.infrastructure.order.jpa;


import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.*;
import be.kdg.sa.backend.infrastructure.basket.jpa.JpaBasketEntity;
import jakarta.persistence.*;
import jakarta.persistence.Entity;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class JpaOrderEntity {
    @Id
    private UUID id;
    private UUID restaurantId;
    private UUID customerId;
    private Timestamp time;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    private JpaMoney money;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "basket_id")
    private JpaBasketEntity basket;

    public JpaOrderEntity(UUID id, UUID restaurantId, UUID customerId, Timestamp time, OrderStatus status, JpaMoney money, JpaBasketEntity basket) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.customerId = customerId;
        this.time = time;
        this.status = status;
        this.money = money;
        this.basket = basket;
    }

    protected JpaOrderEntity() {
    }

    public Order toDomain() {
        return new Order(
                new OrderId(id),
                restaurantId,
                new CustomerId(customerId),
                time,
                status,
                money.toDomain(),
                basket.toDomain()
        );
    }

    public static JpaOrderEntity fromDomain(Order order) {
        return new JpaOrderEntity(
                order.getId().id(),
                order.getRestaurantId(),
                order.getCustomerId().id(),
                order.getTime(),
                order.getStatus(),
                JpaMoney.fromDomain(order.getMoney()),
                JpaBasketEntity.fromDomain(order.getBasket())
        );
    }
}

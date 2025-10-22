package be.kdg.sa.backend.infrastructure.order.jpa;


import be.kdg.sa.backend.domain.order.*;
import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class JpaOrderEntity {
    @Id
    private UUID id;
    private UUID restaurantId;
    private Timestamp time;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    private JpaMoney money;

    @ElementCollection
    @CollectionTable(
            name = "ordered_dishes",
            joinColumns = @JoinColumn(name = "order_id")
    )
    private List<JpaOrderedDish> items;

    public JpaOrderEntity(UUID id, UUID restaurantId, Timestamp time, OrderStatus status, JpaMoney money, List<JpaOrderedDish> items) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.time = time;
        this.status = status;
        this.money = money;
        this.items = items;
    }

    public JpaOrderEntity() {
    }

    public Order toDomain() {
        return new Order(
                new OrderId(id),
                restaurantId,
                time,
                status,
                money.toDomain(),
                items.stream().map(JpaOrderedDish::toDomain).toList()
        );
    }

    public static JpaOrderEntity fromDomain(Order order) {
        return new JpaOrderEntity(
                order.getId().id(),
                order.getRestaurantId(),
                order.getTime(),
                order.getStatus(),
                JpaMoney.fromDomain(order.getMoney()),
                JpaOrderedDish.fromDomain(order.getItems())
        );
    }
}

package be.kdg.sa.backend.infrastructure.order.jpa;

import be.kdg.sa.backend.domain.order.OrderedDish;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;

import java.util.List;
import java.util.UUID;

@Embeddable
public class JpaOrderedDish {
    private UUID dishId;
    private int quantity;

    protected JpaOrderedDish() {
    }

    public JpaOrderedDish(UUID dishId, int quantity) {
        this.dishId = dishId;
        this.quantity = quantity;
    }

    public static List<JpaOrderedDish> fromDomain(List<OrderedDish> items) {
        return items.stream()
                .map(item -> new JpaOrderedDish(item.getDishId(), item.getQuantity()))
                .toList();
    }

    public OrderedDish toDomain() {
        return new OrderedDish(dishId, quantity);
    }
}

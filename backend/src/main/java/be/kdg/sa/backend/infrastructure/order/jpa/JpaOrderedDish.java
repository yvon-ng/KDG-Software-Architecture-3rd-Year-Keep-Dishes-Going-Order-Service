package be.kdg.sa.backend.infrastructure.order.jpa;

import be.kdg.sa.backend.domain.order.OrderedDish;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;

import java.util.List;
import java.util.UUID;

@Embeddable
public class JpaOrderedDish {
    private String dishName;
    private int quantity;

    protected JpaOrderedDish() {
    }

    public JpaOrderedDish(String dishName, int quantity) {
        this.dishName = dishName;
        this.quantity = quantity;
    }

    public static List<JpaOrderedDish> fromDomain(List<OrderedDish> items) {
        return items.stream()
                .map(item -> new JpaOrderedDish(item.getDishName(), item.getQuantity()))
                .toList();
    }

    public OrderedDish toDomain() {
        return new OrderedDish(dishName, quantity);
    }
}

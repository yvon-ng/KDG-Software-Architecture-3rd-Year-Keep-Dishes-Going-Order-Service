package be.kdg.sa.backend.infrastructure.order.jpa;

import be.kdg.sa.backend.domain.order.OrderedDish;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Embeddable
public class JpaOrderedDish {
    private String dishName;
    private int quantity;
    private BigDecimal price;

    protected JpaOrderedDish() {
    }

    public JpaOrderedDish(String dishName, int quantity, BigDecimal price) {
        this.dishName = dishName;
        this.quantity = quantity;
        this.price = price;
    }

    public static List<JpaOrderedDish> fromDomain(List<OrderedDish> items) {
        return items.stream()
                .map(item -> new JpaOrderedDish(item.getDishName(), item.getQuantity(), item.getPrice()))
                .toList();
    }

    public OrderedDish toDomain() {
        return new OrderedDish(dishName, quantity, price);
    }
}

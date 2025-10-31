package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.domain.order.OrderedDish;
import org.jmolecules.ddd.annotation.ValueObject;

import java.math.BigDecimal;

@ValueObject
public record OrderedDishDto(
        String dishName,
        int quantity,
        BigDecimal price
) {
    public static OrderedDishDto fromDomain(OrderedDish orderedDish) {
        return new OrderedDishDto(orderedDish.getDishName(), orderedDish.getQuantity(), orderedDish.getPrice());
    }
}

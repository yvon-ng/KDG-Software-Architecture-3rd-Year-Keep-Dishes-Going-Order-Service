package be.kdg.sa.backend.api.order;

import be.kdg.sa.backend.domain.order.OrderedDish;
import org.jmolecules.ddd.annotation.ValueObject;

import java.math.BigDecimal;

@ValueObject
public record OrderedDishDto(
        String dishName,
        int quantity,
        BigDecimal oldPrice,
        BigDecimal currentPrice
) {
    public static OrderedDishDto fromDomain(OrderedDish orderedDish, BigDecimal currentPrice) {
        if (orderedDish.getPrice().compareTo(currentPrice) != 0) {
            return new OrderedDishDto(
                    orderedDish.getDishName(),
                    orderedDish.getQuantity(),
                    orderedDish.getPrice(),
                    currentPrice
            );
        }
        return new OrderedDishDto(orderedDish.getDishName(), orderedDish.getQuantity(), orderedDish.getPrice(), orderedDish.getPrice());
    }

    public OrderedDish toDomain() {
        return new OrderedDish(dishName, quantity, currentPrice);
    }
}

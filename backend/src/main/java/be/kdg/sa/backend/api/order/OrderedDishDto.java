package be.kdg.sa.backend.api.order;

import be.kdg.sa.backend.domain.order.OrderedDish;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public record OrderedDishDto(
        String dishId,
        int quantity
) {
    public static OrderedDishDto fromDomain(OrderedDish orderedDish) {
        return new OrderedDishDto(orderedDish.getDishId().toString(), orderedDish.getQuantity());
    }
}

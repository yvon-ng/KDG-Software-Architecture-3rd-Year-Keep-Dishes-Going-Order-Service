package be.kdg.sa.backend.api.order;

import be.kdg.sa.backend.api.basket.BasketDto;
import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.order.Order;
import org.jmolecules.ddd.annotation.ValueObject;

import java.math.BigDecimal;

@ValueObject
public record OrderDto(
        String currency,
        BigDecimal amount,
        BasketDto basket
) {
    public static OrderDto fromDomain(Order order) {
        return new OrderDto(order.getMoney().currency().getCurrencyCode(), order.getMoney().amount() , BasketDto.fromDomain(order.getBasket()));
    }
}

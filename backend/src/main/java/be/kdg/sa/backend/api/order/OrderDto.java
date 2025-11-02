package be.kdg.sa.backend.api.order;

import be.kdg.sa.backend.api.basket.OrderedDishDto;
import be.kdg.sa.backend.domain.order.Order;
import org.jmolecules.ddd.annotation.ValueObject;

import java.math.BigDecimal;
import java.util.List;

//@ValueObject
//public record OrderDto(
//        String currency,
//        BigDecimal amount,
//        List<OrderedDishDto> items
//) {
//    public static OrderDto fromDomain(Order order) {
//        return new OrderDto(order.getMoney().currency().getCurrencyCode(), order.getMoney().amount() , order.getBasket().getBasketItems().stream().map(OrderedDishDto::fromDomain).toList());
//    }
//}

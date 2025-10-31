package be.kdg.sa.backend.domain.order;

import be.kdg.sa.backend.domain.basket.Basket;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.sql.Timestamp;

@AllArgsConstructor
@Getter
@ToString
public class Order {
    private OrderId id;
    private Timestamp time;
    private OrderStatus status;
    private Money money;
    private Basket basket;
}

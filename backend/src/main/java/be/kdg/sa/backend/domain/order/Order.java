package be.kdg.sa.backend.domain.order;

import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.sql.Timestamp;
import java.util.UUID;

@AllArgsConstructor
@Getter
@ToString
public class Order {
    private OrderId id;
    private UUID restaurantId;
    private CustomerId customerId;
    private Timestamp time;
    private OrderStatus status;
    private Money money;
    private Basket basket;
}

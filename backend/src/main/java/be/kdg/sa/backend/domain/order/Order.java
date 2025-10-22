package be.kdg.sa.backend.domain.order;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Getter
@ToString
public class Order {
    private OrderId id;
    private UUID restaurantId;
    private Timestamp time;
    private OrderStatus status;
    private Money money;
    private List<OrderedDish> items;

//    public Order (UUID restaurantId, Timestamp time, Money money, Collection<OrderedDish> items){
//        this.restaurantId = restaurantId;
//        this.time = time;
//        this.money = money;
//        this.items = items;
//    }
}

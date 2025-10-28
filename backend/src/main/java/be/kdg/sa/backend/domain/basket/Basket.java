package be.kdg.sa.backend.domain.basket;

import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.OrderedDish;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.AggregateRoot;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AggregateRoot
@AllArgsConstructor
@Getter
public class Basket {
    private BasketId id;
    private CustomerId customerId;
    private UUID restaurantId;
    private List<OrderedDish> basketItems;

    public void addItem(OrderedDish orderedDish) {
        basketItems.add(orderedDish);
    }

    public Basket(BasketId id, CustomerId customerId, UUID restaurantId) {
        this.id = id;
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        basketItems = new ArrayList<>();
    }
}

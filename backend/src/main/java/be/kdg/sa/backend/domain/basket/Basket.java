package be.kdg.sa.backend.domain.basket;

import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.OrderedDish;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jmolecules.ddd.annotation.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@AllArgsConstructor
@Getter
public class Basket {
    @Id
    private BasketId id;
    private CustomerId customerId;
    private UUID restaurantId;
    private List<OrderedDish> basketItems;

    public void addItem(OrderedDish orderedDish) {
        basketItems.add(orderedDish);
    }

//    public Basket(BasketId id, CustomerId customerId, UUID restaurantId, List<OrderedDish> basketItems) {
//        this.id = id;
//        this.customerId = customerId;
//        this.restaurantId = restaurantId;
//        this.basketItems = basketItems;
//    }


}

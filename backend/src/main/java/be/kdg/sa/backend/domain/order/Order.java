package be.kdg.sa.backend.domain.order;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString
public class Order {
    private int id;
    private String name;
    private double totalPrice;
    private String description;
}

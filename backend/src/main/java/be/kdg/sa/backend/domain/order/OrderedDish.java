package be.kdg.sa.backend.domain.order;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class OrderedDish {
    private String dishName;
    private int quantity;
}

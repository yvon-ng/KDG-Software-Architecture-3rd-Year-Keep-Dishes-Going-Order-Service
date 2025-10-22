package be.kdg.sa.backend.domain.order;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;


@AllArgsConstructor
@Getter
public class OrderedDish {
    private UUID dishId;
    private int quantity;
}

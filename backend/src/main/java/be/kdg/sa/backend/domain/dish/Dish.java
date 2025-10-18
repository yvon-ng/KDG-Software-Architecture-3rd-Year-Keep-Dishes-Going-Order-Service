package be.kdg.sa.backend.domain.dish;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class Dish {
//    private DishId id;
    private String name;
    private String description;
    private BigDecimal price;
    private int preparationTime;
    private String category;
    private String tag;
    private String availability;
}

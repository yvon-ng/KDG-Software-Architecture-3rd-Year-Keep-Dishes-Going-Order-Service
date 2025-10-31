package be.kdg.sa.backend.domain.menu;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;


@Getter
@AllArgsConstructor
public class Dish {
    private String name;
    private String description;
    private BigDecimal price;
    private int preparationTime;
    private String category;
    private List<String> tags;
    private String availability;
}

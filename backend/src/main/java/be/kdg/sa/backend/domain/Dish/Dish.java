package be.kdg.sa.backend.domain.Dish;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Dish {
    private int id;
    private String name;
    private String description;
    private double price;

    public Dish(int id, String name, double price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }


}

package be.kdg.sa.backend.domain.menu;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Menu {
    private String name;
    private List<Dish> dishes;
}

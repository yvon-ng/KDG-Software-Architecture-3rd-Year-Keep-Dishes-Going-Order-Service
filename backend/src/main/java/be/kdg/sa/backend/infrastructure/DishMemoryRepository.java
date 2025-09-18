package be.kdg.sa.backend.infrastructure;

import be.kdg.sa.backend.domain.Dish.Dish;
import be.kdg.sa.backend.domain.DishRepository.DishRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class DishMemoryRepository implements DishRepository {

    private final Map<Integer, Dish> data = new HashMap<>(Map.of(
            1, new Dish(1, "Margherita Pizza", 8.50, "Classic pizza with tomato sauce, fresh mozzarella, and basil."),
            2, new Dish(2, "Spaghetti Bolognese", 10.00, "Al dente spaghetti with rich beef and tomato ragù."),
            3, new Dish(3, "Caesar Salad", 7.25, "Crisp romaine, parmesan, croutons, and house Caesar dressing."),
            4, new Dish(4, "Grilled Chicken", 11.75, "Herb-marinated chicken breast served with seasonal vegetables."),
            5, new Dish(5, "Tomato Soup", 5.50, "Creamy tomato soup finished with basil oil."),
            6, new Dish(6, "Cheeseburger", 9.25, "Beef patty, cheddar, lettuce, tomato, pickles, and house sauce."),
            7, new Dish(7, "Sushi Platter", 14.00, "Assorted nigiri and rolls with soy, wasabi, and ginger."),
            8, new Dish(8, "Pad Thai", 12.00, "Stir-fried rice noodles with tamarind, egg, tofu, and peanuts."),
            9, new Dish(9, "Tacos", 8.75, "Three soft tortillas with spiced meat, salsa, and cilantro."),
            10, new Dish(10, "Chocolate Cake", 4.95, "Moist chocolate cake with dark chocolate ganache.")
    ));

    @Override
    public Collection<Dish> getAllDishes() {
        return data.values();
    }
}

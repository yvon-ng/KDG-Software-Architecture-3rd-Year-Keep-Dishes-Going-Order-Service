package be.kdg.sa.backend.api.basket;

import java.util.List;

public record BasketDto(List<OrderedDishDto> dishes) {
}

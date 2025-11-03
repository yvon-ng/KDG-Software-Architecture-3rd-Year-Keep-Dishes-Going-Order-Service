package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.api.order.OrderedDishDto;
import be.kdg.sa.backend.domain.basket.Basket;

import java.util.List;
import java.util.stream.Collectors;

public record BasketDto(List<OrderedDishDto> basketItems) {

    public static BasketDto fromDomain(Basket basket) {
        return new BasketDto(basket.getBasketItems().stream()
                .map(dish -> OrderedDishDto.fromDomain(dish, dish.getPrice()))
                .collect(Collectors.toList()));
    }
}

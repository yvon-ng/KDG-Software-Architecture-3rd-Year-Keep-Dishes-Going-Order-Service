package be.kdg.sa.backend.api.basket;

import be.kdg.sa.backend.domain.basket.Basket;

import java.util.List;

public record BasketDto(List<OrderedDishDto> dishes) {
    public static BasketDto fromDomain(final Basket basket) {
        return new BasketDto(basket.getBasketItems().stream().map(OrderedDishDto::fromDomain).toList());
    }
}

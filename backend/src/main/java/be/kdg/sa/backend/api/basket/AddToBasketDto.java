package be.kdg.sa.backend.api.basket;

import org.jmolecules.ddd.annotation.ValueObject;

import java.math.BigDecimal;

@ValueObject
public record AddToBasketDto(String dishName,
                             int quantity,
                             BigDecimal price)
{}

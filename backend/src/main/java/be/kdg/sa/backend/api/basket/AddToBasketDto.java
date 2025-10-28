package be.kdg.sa.backend.api.basket;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record AddToBasketDto(UUID basketId,
//                             UUID customerId,
                             UUID restaurantId,
                             String dishName,
                             int quantity)
{}

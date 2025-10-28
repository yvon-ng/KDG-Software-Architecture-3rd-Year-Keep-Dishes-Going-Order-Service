package be.kdg.sa.backend.domain.basket;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record BasketId(UUID id) {
}

package be.kdg.sa.backend.domain.costumer;

import org.jmolecules.ddd.annotation.ValueObject;

import java.util.UUID;

@ValueObject
public record CustomerId(UUID id) {
}

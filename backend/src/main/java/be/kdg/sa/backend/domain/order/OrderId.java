package be.kdg.sa.backend.domain.order;

import be.kdg.sa.backend.domain.restaurant.Restaurant;
import org.springframework.util.Assert;

import java.util.UUID;

public record OrderId(UUID id) {
    public OrderId {
        Assert.notNull(id, "id must not be null");
    }
}

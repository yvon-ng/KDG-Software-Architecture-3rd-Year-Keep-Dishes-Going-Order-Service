package be.kdg.sa.backend.domain.order;

import lombok.Getter;
import org.jmolecules.ddd.annotation.ValueObject;
import org.springframework.util.Assert;

import java.math.BigDecimal;
import java.util.Currency;

@ValueObject
public record Money(Currency currency, BigDecimal amount) {
    public Money {
        Assert.notNull(currency, "currency symbol must not be null");
        Assert.notNull(amount, "amount must not be null");
    }
}

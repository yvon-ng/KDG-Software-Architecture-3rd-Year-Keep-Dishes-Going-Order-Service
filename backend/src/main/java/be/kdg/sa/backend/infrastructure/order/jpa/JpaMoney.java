package be.kdg.sa.backend.infrastructure.order.jpa;

import be.kdg.sa.backend.domain.order.Money;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.util.Currency;

@Embeddable
public class JpaMoney {
    private String currency;
    private BigDecimal amount;

    private JpaMoney(Currency currency, BigDecimal amount) {
        this.currency = currency.getCurrencyCode();
        this.amount = amount;
    }

    protected JpaMoney() {}

    public static JpaMoney fromDomain(Money money) {
        return new JpaMoney(money.currency(), money.amount());
    }

    public Money toDomain() {
        return new Money(Currency.getInstance(currency), amount);
    }
}

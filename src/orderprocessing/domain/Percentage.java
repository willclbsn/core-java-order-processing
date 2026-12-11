package orderprocessing.domain;

import java.math.BigDecimal;
import java.util.Objects;

public record Percentage(BigDecimal value) {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    public Percentage {
        Objects.requireNonNull(value, "value must not be null");
        if (value.signum() < 0 || value.compareTo(HUNDRED) > 0) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100: " + value);
        }
    }

    public static Percentage of(int value) {
        return new Percentage(BigDecimal.valueOf(value));
    }

    public Money applyTo(Money money) {
        Objects.requireNonNull(money, "money must not be null");
        return money.times(value.movePointLeft(2));
    }

    @Override
    public String toString() {
        return value.stripTrailingZeros().toPlainString() + "%";
    }
}

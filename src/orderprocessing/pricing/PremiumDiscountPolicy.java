package orderprocessing.pricing;

import orderprocessing.domain.Money;
import orderprocessing.domain.Order;
import orderprocessing.domain.Percentage;
import java.util.Objects;

public final class PremiumDiscountPolicy implements DiscountPolicy {

    private final int bulkThreshold;
    private final Percentage bulkRate;
    private final Percentage standardRate;

    public PremiumDiscountPolicy(int bulkThreshold, Percentage bulkRate, Percentage standardRate) {
        if (bulkThreshold < 0) {
            throw new IllegalArgumentException("bulkThreshold cannot be negative: " + bulkThreshold);
        }
        this.bulkThreshold = bulkThreshold;
        this.bulkRate = Objects.requireNonNull(bulkRate, "bulkRate must not be null");
        this.standardRate = Objects.requireNonNull(standardRate, "standardRate must not be null");
    }

    public static PremiumDiscountPolicy standard() {
        return new PremiumDiscountPolicy(3, Percentage.of(15), Percentage.of(10));
    }

    @Override
    public Money discountFor(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        return switch (order.client().tier()) {
            case REGULAR -> Money.ZERO;
            case PREMIUM -> rateFor(order.quantity()).applyTo(order.subtotal());
        };
    }

    private Percentage rateFor(int quantity) {
        return quantity > bulkThreshold ? bulkRate : standardRate;
    }
}

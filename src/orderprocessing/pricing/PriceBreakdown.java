package orderprocessing.pricing;

import orderprocessing.domain.Money;
import orderprocessing.domain.Order;
import java.util.Objects;

public record PriceBreakdown(Money subtotal, Money discount, Money total) {

    public PriceBreakdown {
        Objects.requireNonNull(subtotal, "subtotal must not be null");
        Objects.requireNonNull(discount, "discount must not be null");
        Objects.requireNonNull(total, "total must not be null");
        if (discount.compareTo(subtotal) > 0) {
            throw new IllegalArgumentException("discount cannot exceed the subtotal");
        }
        if (!total.equals(subtotal.minus(discount))) {
            throw new IllegalArgumentException("total must be the subtotal minus the discount");
        }
    }

    public static PriceBreakdown of(Order order, DiscountPolicy policy) {
        Objects.requireNonNull(order, "order must not be null");
        Objects.requireNonNull(policy, "policy must not be null");
        Money subtotal = order.subtotal();
        Money discount = policy.discountFor(order);
        if (discount.compareTo(subtotal) > 0) {
            throw new IllegalStateException("The discount policy returned more than the subtotal");
        }
        return new PriceBreakdown(subtotal, discount, subtotal.minus(discount));
    }
}

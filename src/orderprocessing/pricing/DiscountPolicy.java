package orderprocessing.pricing;

import orderprocessing.domain.Money;
import orderprocessing.domain.Order;

@FunctionalInterface
public interface DiscountPolicy {

    Money discountFor(Order order);

    static DiscountPolicy none() {
        return order -> Money.ZERO;
    }
}

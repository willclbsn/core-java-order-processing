package orderprocessing.payment;

import orderprocessing.domain.Money;
import java.util.List;
import java.util.Objects;

public record InstallmentPlan(List<Money> installments) {

    public InstallmentPlan {
        Objects.requireNonNull(installments, "installments must not be null");
        if (installments.isEmpty()) {
            throw new IllegalArgumentException("A plan needs at least one installment");
        }
        installments = List.copyOf(installments);
    }

    public static InstallmentPlan of(Money total, int count) {
        Objects.requireNonNull(total, "total must not be null");
        return new InstallmentPlan(total.split(count));
    }

    public int count() {
        return installments.size();
    }

    public Money total() {
        return installments.stream().reduce(Money.ZERO, Money::plus);
    }
}

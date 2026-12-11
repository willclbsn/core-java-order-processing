package orderprocessing.checkout;

import orderprocessing.domain.Money;
import orderprocessing.domain.Order;
import orderprocessing.fulfillment.Delivery;
import orderprocessing.fulfillment.Stock;
import orderprocessing.output.Output;
import orderprocessing.payment.InstallmentPlan;
import orderprocessing.pricing.DiscountPolicy;
import orderprocessing.pricing.PriceBreakdown;
import java.util.List;
import java.util.Objects;

public final class OrderProcessor {

    private final DiscountPolicy discountPolicy;
    private final Stock stock;
    private final Delivery delivery;
    private final Output output;

    public OrderProcessor(DiscountPolicy discountPolicy, Stock stock, Delivery delivery, Output output) {
        this.discountPolicy = Objects.requireNonNull(discountPolicy, "discountPolicy must not be null");
        this.stock = Objects.requireNonNull(stock, "stock must not be null");
        this.delivery = Objects.requireNonNull(delivery, "delivery must not be null");
        this.output = Objects.requireNonNull(output, "output must not be null");
    }

    public void process(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        PriceBreakdown price = PriceBreakdown.of(order, discountPolicy);
        InstallmentPlan plan = InstallmentPlan.of(price.total(), order.installments());
        List<Stock.Movement> movements = stock.withdraw(order.quantity());

        printSummary(order, price);
        output.blankLine();
        printPayment(plan);
        output.blankLine();
        printShipping();
        output.blankLine();
        printStockUpdate(movements);
    }

    private void printSummary(Order order, PriceBreakdown price) {
        output.line("Processing your order...");
        output.line("Product: " + order.product().name());
        output.line("Category: " + order.product().category());
        output.line("Price: " + order.product().price());
        output.line("Quantity: " + order.quantity());
        output.line("Subtotal: " + price.subtotal());
        output.line("Discount: " + price.discount());
        output.line("Total: " + price.total());
    }

    private void printPayment(InstallmentPlan plan) {
        output.line("Payment in " + plan.count() + "x:");
        List<Money> installments = plan.installments();
        for (int index = 0; index < installments.size(); index++) {
            output.line("Installment " + (index + 1) + ": " + installments.get(index));
        }
    }

    private void printShipping() {
        output.line("Shipping countdown:");
        delivery.countdown().forEach(days -> output.line(days + " day(s) remaining."));
        output.line("Delivered!");
    }

    private void printStockUpdate(List<Stock.Movement> movements) {
        output.line("Stock update:");
        movements.forEach(movement -> output.line(
                movement.unitsDelivered() + " unit(s) delivered. In stock: " + movement.remaining()));
    }
}

package orderprocessing;

import orderprocessing.checkout.OrderProcessor;
import orderprocessing.domain.Client;
import orderprocessing.domain.Cpf;
import orderprocessing.domain.CustomerTier;
import orderprocessing.domain.Money;
import orderprocessing.domain.Order;
import orderprocessing.domain.Product;
import orderprocessing.fulfillment.Delivery;
import orderprocessing.fulfillment.Stock;
import orderprocessing.output.ConsoleOutput;
import orderprocessing.pricing.PremiumDiscountPolicy;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        try {
            Client client = new Client("Cerginho da Pereira Nunes", Cpf.of("043.004.980-32"), CustomerTier.PREMIUM);
            Product product = new Product("Headphone", "Electronics", Money.of(150));
            Order order = new Order(client, product, 4, 3);

            OrderProcessor processor = new OrderProcessor(
                    PremiumDiscountPolicy.standard(),
                    new Stock(10),
                    new Delivery(3),
                    new ConsoleOutput());
            processor.process(order);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.err.println("The order could not be processed: " + e.getMessage());
            System.exit(1);
        }
    }
}

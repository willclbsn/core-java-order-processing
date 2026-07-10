package ecommerce.service;
import ecommerce.model.*;

public class OrderProcessor {

    public static void process(Order order) {
        System.out.println("Processing your order...");
        System.out.println("Product: " + order.getProduct().getName());
        System.out.println("Category: " + order.getProduct().getCategory());
        System.out.println("Price: $" + order.getProduct().getPrice());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Subtotal: $" + order.getSubtotal());
        System.out.println("Discount: $" + order.getDiscount());
        System.out.println("Total: $" + order.getTotal());
        System.out.println();
        System.out.println("Payment in " + order.getInstallments() + "x:");
        for (int i = 1; i <= order.getInstallments(); i++) {
            System.out.println("Installment " + i + ": $" + (order.getTotal() / order.getInstallments()));
        }
        System.out.println();
        System.out.println("Shipping countdown:");
        Delivery delivery = new Delivery(3);
        delivery.countdown();
        System.out.println();
        System.out.println("Stock update:");
        Stock stockUpdate = new Stock(10);
        stockUpdate.stockUpdate(order.getQuantity());
    }
}
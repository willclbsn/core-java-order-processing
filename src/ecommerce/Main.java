package ecommerce;

import ecommerce.model.*;
import ecommerce.service.*;

public class Main {
    public static void main(String[] args) {
        Client client = new Client("Cerginho da Pereira Nunes", "043.004.980-32", true);
        Product product = new Product("Gaming Mouse", "Electronics", 35);
        Order order = new Order(client, product, 4, 5);
        OrderProcessor.process(order);
    }
}
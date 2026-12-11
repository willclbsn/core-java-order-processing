package orderprocessing.domain;

import java.util.Objects;

public record Order(Client client, Product product, int quantity, int installments) {

    public Order {
        Objects.requireNonNull(client, "client must not be null");
        Objects.requireNonNull(product, "product must not be null");
        if (quantity < 1) {
            throw new IllegalArgumentException("quantity must be at least 1: " + quantity);
        }
        if (installments < 1) {
            throw new IllegalArgumentException("installments must be at least 1: " + installments);
        }
    }

    public Money subtotal() {
        return product.price().times(quantity);
    }
}

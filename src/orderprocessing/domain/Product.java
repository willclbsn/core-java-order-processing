package orderprocessing.domain;

import java.util.Objects;

public record Product(String name, String category, Money price) {

    public Product {
        name = Validation.requireText(name, "name");
        category = Validation.requireText(category, "category");
        Objects.requireNonNull(price, "price must not be null");
        if (price.isZero()) {
            throw new IllegalArgumentException("price must be greater than zero");
        }
    }
}

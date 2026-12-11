package orderprocessing.fulfillment;

import java.util.ArrayList;
import java.util.List;

public final class Stock {

    private int available;

    public Stock(int available) {
        if (available < 0) {
            throw new IllegalArgumentException("Stock cannot be negative: " + available);
        }
        this.available = available;
    }

    public synchronized int available() {
        return available;
    }

    public synchronized List<Movement> withdraw(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1: " + quantity);
        }
        if (quantity > available) {
            throw new InsufficientStockException(quantity, available);
        }
        List<Movement> movements = new ArrayList<>(quantity);
        for (int unit = 1; unit <= quantity; unit++) {
            available--;
            movements.add(new Movement(unit, available));
        }
        return List.copyOf(movements);
    }

    public record Movement(int unitsDelivered, int remaining) {
    }
}

package orderprocessing.fulfillment;

import java.io.Serial;

public class InsufficientStockException extends IllegalStateException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final int requested;
    private final int available;

    public InsufficientStockException(int requested, int available) {
        super("Not enough stock: requested %d, available %d".formatted(requested, available));
        this.requested = requested;
        this.available = available;
    }

    public int requested() {
        return requested;
    }

    public int available() {
        return available;
    }
}

package orderprocessing.fulfillment;

import java.util.List;
import java.util.stream.IntStream;

public record Delivery(int days) {

    public Delivery {
        if (days < 1) {
            throw new IllegalArgumentException("A delivery takes at least 1 day: " + days);
        }
    }

    public List<Integer> countdown() {
        return IntStream.iterate(days, day -> day >= 1, day -> day - 1).boxed().toList();
    }
}

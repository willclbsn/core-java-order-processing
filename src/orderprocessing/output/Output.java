package orderprocessing.output;

@FunctionalInterface
public interface Output {

    void line(String text);

    default void blankLine() {
        line("");
    }
}

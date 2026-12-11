package orderprocessing.output;

import java.io.PrintStream;
import java.util.Objects;

public final class ConsoleOutput implements Output {

    private final PrintStream stream;

    public ConsoleOutput() {
        this(System.out);
    }

    public ConsoleOutput(PrintStream stream) {
        this.stream = Objects.requireNonNull(stream, "stream must not be null");
    }

    @Override
    public void line(String text) {
        stream.println(text);
    }
}

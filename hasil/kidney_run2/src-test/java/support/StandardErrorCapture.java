package support;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class StandardErrorCapture implements AutoCloseable {
    private final PrintStream original = System.err;
    private final ByteArrayOutputStream output = new ByteArrayOutputStream();
    private final PrintStream capture;

    public StandardErrorCapture() {
        capture = new PrintStream(output, true, StandardCharsets.UTF_8);
        System.setErr(capture);
    }

    public String output() {
        return output.toString(StandardCharsets.UTF_8);
    }

    @Override
    public void close() {
        System.setErr(original);
        capture.close();
    }
}

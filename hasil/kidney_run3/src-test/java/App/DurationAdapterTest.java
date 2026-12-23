package App;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import java.time.format.DateTimeParseException;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;

class DurationAdapterTest {

    private final DurationAdapter adapter = new DurationAdapter();

    @ParameterizedTest
    @MethodSource("durations")
    void shouldRoundTripDuration(Duration value) throws Exception {
        // Arrange / Act
        String encoded = adapter.marshal(value);

        // Assert
        assertThat(adapter.unmarshal(encoded)).isEqualTo(value);
    }

    @Test
    void shouldRejectInvalidDuration() {
        // Act / Assert
        assertThatThrownBy(() -> adapter.unmarshal("not-a-duration"))
                .isInstanceOf(DateTimeParseException.class);
    }

    private static Stream<Duration> durations() {
        return Stream.of(
                Duration.ZERO,
                Duration.ofNanos(1),
                Duration.ofSeconds(-1, 500_000_000),
                Duration.ofSeconds(Long.MAX_VALUE, 999_999_999),
                Duration.ofSeconds(Long.MIN_VALUE));
    }
}

package App;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LocalTimeAdapterTest {

    private final LocalTimeAdapter adapter = new LocalTimeAdapter();

    @ParameterizedTest
    @MethodSource("times")
    void shouldRoundTripTime(LocalTime value) throws Exception {
        // Arrange / Act
        String encoded = adapter.marshal(value);

        // Assert
        assertThat(adapter.unmarshal(encoded)).isEqualTo(value);
    }

    @Test
    void shouldRejectInvalidTime() {
        // Act / Assert
        assertThatThrownBy(() -> adapter.unmarshal("25:61"))
                .isInstanceOf(DateTimeParseException.class);
    }

    private static Stream<LocalTime> times() {
        return Stream.of(
                LocalTime.MIDNIGHT,
                LocalTime.NOON,
                LocalTime.MAX);
    }
}

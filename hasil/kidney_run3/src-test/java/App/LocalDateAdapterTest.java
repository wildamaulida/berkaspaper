package App;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LocalDateAdapterTest {

    private final LocalDateAdapter adapter = new LocalDateAdapter();

    @ParameterizedTest
    @MethodSource("dates")
    void shouldRoundTripDate(LocalDate value) throws Exception {
        // Arrange / Act
        String encoded = adapter.marshal(value);

        // Assert
        assertThat(adapter.unmarshal(encoded)).isEqualTo(value);
    }

    @Test
    void shouldRejectInvalidDate() {
        // Act / Assert
        assertThatThrownBy(() -> adapter.unmarshal("2025-02-29"))
                .isInstanceOf(DateTimeParseException.class);
    }

    private static Stream<LocalDate> dates() {
        return Stream.of(
                LocalDate.of(2024, 2, 29),
                LocalDate.MIN,
                LocalDate.MAX);
    }
}

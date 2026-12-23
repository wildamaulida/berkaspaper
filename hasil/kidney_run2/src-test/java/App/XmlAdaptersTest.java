package App;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class XmlAdaptersTest {

    private final DurationAdapter durationAdapter = new DurationAdapter();
    private final LocalDateAdapter localDateAdapter = new LocalDateAdapter();
    private final LocalTimeAdapter localTimeAdapter = new LocalTimeAdapter();

    @ParameterizedTest
    @CsvSource({"PT0S, PT0S", "PT1H30M, PT1H30M", "PT-15M, PT-15M"})
    void shouldRoundTripDuration(String text, String expected) throws Exception {
        Duration value = durationAdapter.unmarshal(text);

        assertThat(value).isEqualTo(Duration.parse(expected));
        assertThat(durationAdapter.marshal(value)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"2024-02-29, 2024-02-29", "2000-01-01, 2000-01-01", "9999-12-31, 9999-12-31"})
    void shouldRoundTripLocalDate(String text, String expected) throws Exception {
        LocalDate value = localDateAdapter.unmarshal(text);

        assertThat(value).isEqualTo(LocalDate.parse(expected));
        assertThat(localDateAdapter.marshal(value)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"00:00:00, 00:00", "12:34:56, 12:34:56", "23:59:59.999999999, 23:59:59.999999999"})
    void shouldRoundTripLocalTime(String text, String expected) throws Exception {
        LocalTime value = localTimeAdapter.unmarshal(text);

        assertThat(value).isEqualTo(LocalTime.parse(expected));
        assertThat(localTimeAdapter.marshal(value)).isEqualTo(expected);
    }

    @Test
    void shouldRejectInvalidDurationText() {
        assertThatThrownBy(() -> durationAdapter.unmarshal("1h"))
                .isInstanceOf(DateTimeParseException.class);
    }

    @Test
    void shouldRejectInvalidDateText() {
        assertThatThrownBy(() -> localDateAdapter.unmarshal("2025-02-29"))
                .isInstanceOf(DateTimeParseException.class);
    }

    @Test
    void shouldRejectInvalidTimeText() {
        assertThatThrownBy(() -> localTimeAdapter.unmarshal("24:00"))
                .isInstanceOf(DateTimeParseException.class);
    }
}

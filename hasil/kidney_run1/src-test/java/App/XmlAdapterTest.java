package App;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import java.time.format.DateTimeParseException;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class XmlAdapterTest {

    @Test
    void shouldRoundTripDateXmlValues() throws Exception {
        LocalDateAdapter dateAdapter = new LocalDateAdapter();

        assertThat(dateAdapter.unmarshal("2025-03-04")).isEqualTo(LocalDate.of(2025, 3, 4));
        assertThat(dateAdapter.marshal(LocalDate.of(2025, 3, 4))).isEqualTo("2025-03-04");
    }

    @Test
    void shouldRoundTripTimeXmlValues() throws Exception {
        LocalTimeAdapter timeAdapter = new LocalTimeAdapter();

        assertThat(timeAdapter.unmarshal("09:15:30")).isEqualTo(LocalTime.of(9, 15, 30));
        assertThat(timeAdapter.marshal(LocalTime.of(9, 15, 30))).isEqualTo("09:15:30");
    }

    @Test
    void shouldRoundTripDurationXmlValues() throws Exception {
        DurationAdapter durationAdapter = new DurationAdapter();

        assertThat(durationAdapter.unmarshal("PT1H30M")).isEqualTo(Duration.ofMinutes(90));
        assertThat(durationAdapter.marshal(Duration.ofMinutes(90))).isEqualTo("PT1H30M");
    }

    @Test
    void shouldRejectInvalidDateXmlValues() {
        assertThatThrownBy(() -> new LocalDateAdapter().unmarshal("2025-02-30"))
                .isInstanceOf(DateTimeParseException.class);
    }

    @Test
    void shouldRejectInvalidTimeXmlValues() {
        assertThatThrownBy(() -> new LocalTimeAdapter().unmarshal("25:61"))
                .isInstanceOf(DateTimeParseException.class);
    }

    @Test
    void shouldRejectInvalidDurationXmlValues() {
        assertThatThrownBy(() -> new DurationAdapter().unmarshal("not-a-duration"))
                .isInstanceOf(DateTimeParseException.class);
    }
}

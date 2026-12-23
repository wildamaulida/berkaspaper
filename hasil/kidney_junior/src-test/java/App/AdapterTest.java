package App;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;

class AdapterTest {

    @Test
    void localDateAdapter_marshalDanUnmarshal() throws Exception {
        LocalDateAdapter adapter = new LocalDateAdapter();
        LocalDate tanggal = LocalDate.of(2024, 5, 17);

        String hasil = adapter.marshal(tanggal);
        assertEquals("2024-05-17", hasil);
        assertEquals(tanggal, adapter.unmarshal("2024-05-17"));
    }

    @Test
    void localDateAdapter_formatSalah_throwException() {
        LocalDateAdapter adapter = new LocalDateAdapter();
        assertThrows(DateTimeParseException.class, () -> adapter.unmarshal("17-05-2024"));
    }

    @Test
    void localTimeAdapter_marshalDanUnmarshal() throws Exception {
        LocalTimeAdapter adapter = new LocalTimeAdapter();
        LocalTime jam = LocalTime.of(8, 30);

        assertEquals("08:30", adapter.marshal(jam));
        assertEquals(jam, adapter.unmarshal("08:30"));
        assertEquals(LocalTime.of(14, 5, 10), adapter.unmarshal("14:05:10"));
    }

    @Test
    void localTimeAdapter_formatSalah_throwException() {
        LocalTimeAdapter adapter = new LocalTimeAdapter();
        assertThrows(DateTimeParseException.class, () -> adapter.unmarshal("jam 8"));
    }

    @Test
    void durationAdapter_marshalDanUnmarshal() throws Exception {
        DurationAdapter adapter = new DurationAdapter();
        Duration durasi = Duration.ofMinutes(90);

        assertEquals("PT1H30M", adapter.marshal(durasi));
        assertEquals(durasi, adapter.unmarshal("PT1H30M"));
    }

    @Test
    void durationAdapter_formatSalah_throwException() {
        DurationAdapter adapter = new DurationAdapter();
        assertThrows(DateTimeParseException.class, () -> adapter.unmarshal("90 menit"));
    }
}

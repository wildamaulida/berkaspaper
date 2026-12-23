package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class CairanRecordTest {

    @Test
    void shouldAssignAnIdAndStoreConstructorArguments() {
        LocalDate date = LocalDate.of(2026, 12, 22);
        LocalTime time = LocalTime.of(9, 15);
        CairanRecord record =
                new CairanRecord("user-1", date, time, "Masuk", 250.5, "air", "CAPD");

        assertThat(record.getId()).isNotNull();
        assertThat(record.getUserId()).isEqualTo("user-1");
        assertThat(record.getDate()).isEqualTo(date);
        assertThat(record.getTime()).isEqualTo(time);
        assertThat(record.getType()).isEqualTo("Masuk");
        assertThat(record.getVolume()).isEqualTo(250.5);
        assertThat(record.getSource()).isEqualTo("air");
        assertThat(record.getTreatmentType()).isEqualTo("CAPD");
    }

    @Test
    void shouldSupportDefaultConstructionAndExplicitId() {
        CairanRecord record = new CairanRecord();
        UUID id = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

        assertThat(record.getId()).isNotNull();
        record.setId(id);
        assertThat(record.getId()).isEqualTo(id);
    }

    @Test
    void shouldUpdateMutableRecordFields() {
        CairanRecord record = new CairanRecord();
        LocalDate date = LocalDate.of(2025, 2, 28);
        LocalTime time = LocalTime.of(23, 59);

        record.setUserId("user-2");
        record.setDate(date);
        record.setTime(time);
        record.setType("Keluar");
        record.setVolume(0.0);
        record.setSource("dialysis");

        assertThat(record.getUserId()).isEqualTo("user-2");
        assertThat(record.getDate()).isEqualTo(date);
        assertThat(record.getTime()).isEqualTo(time);
        assertThat(record.getType()).isEqualTo("Keluar");
        assertThat(record.getVolume()).isZero();
        assertThat(record.getSource()).isEqualTo("dialysis");
    }
}

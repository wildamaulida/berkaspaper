package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class CairanRecordTest {

    @Test
    void shouldInitializeAnIdentifierAndStoreConstructorValues() {
        CairanRecord record = new CairanRecord(
                "user-1", LocalDate.of(2025, 2, 3), LocalTime.of(8, 15), "Masuk", 300, "Air", "CAPD");

        assertThat(UUID.fromString(record.getId().toString())).isEqualTo(record.getId());
        assertThat(record.getUserId()).isEqualTo("user-1");
        assertThat(record.getDate()).isEqualTo(LocalDate.of(2025, 2, 3));
        assertThat(record.getTime()).isEqualTo(LocalTime.of(8, 15));
        assertThat(record.getType()).isEqualTo("Masuk");
        assertThat(record.getVolume()).isEqualTo(300);
        assertThat(record.getSource()).isEqualTo("Air");
        assertThat(record.getTreatmentType()).isEqualTo("CAPD");
    }

    @Test
    void shouldAllowMutableRecordPropertiesToBeChanged() {
        CairanRecord record = new CairanRecord();
        UUID id = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        LocalDate date = LocalDate.of(2025, 3, 4);
        LocalTime time = LocalTime.of(10, 30);

        record.setId(id);
        record.setUserId("user-2");
        record.setDate(date);
        record.setTime(time);
        record.setType("Keluar");
        record.setVolume(125);
        record.setSource("CAPD");

        assertThat(record.getId()).isEqualTo(id);
        assertThat(record.getUserId()).isEqualTo("user-2");
        assertThat(record.getDate()).isEqualTo(date);
        assertThat(record.getTime()).isEqualTo(time);
        assertThat(record.getType()).isEqualTo("Keluar");
        assertThat(record.getVolume()).isEqualTo(125);
        assertThat(record.getSource()).isEqualTo("CAPD");
    }
}

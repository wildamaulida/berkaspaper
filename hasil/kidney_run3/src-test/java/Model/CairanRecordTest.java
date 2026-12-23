package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class CairanRecordTest {

    @Test
    void shouldCreateRecordWithGeneratedIdAndSuppliedValues() {
        // Arrange
        LocalDate date = LocalDate.of(2026, 3, 10);
        LocalTime time = LocalTime.of(9, 15);

        // Act
        CairanRecord record = new CairanRecord("user-1", date, time, "Masuk", 250.5, "Air", "CAPD");

        // Assert
        assertThat(UUID.fromString(record.getId().toString())).isEqualTo(record.getId());
        assertThat(record.getUserId()).isEqualTo("user-1");
        assertThat(record.getDate()).isEqualTo(date);
        assertThat(record.getTime()).isEqualTo(time);
        assertThat(record.getType()).isEqualTo("Masuk");
        assertThat(record.getVolume()).isEqualTo(250.5);
        assertThat(record.getSource()).isEqualTo("Air");
        assertThat(record.getTreatmentType()).isEqualTo("CAPD");
    }

    @Test
    void shouldAllowAllMutableRecordFieldsToBeUpdated() {
        // Arrange
        CairanRecord record = new CairanRecord();
        UUID id = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        LocalDate date = LocalDate.of(2026, 3, 11);
        LocalTime time = LocalTime.of(18, 30);

        // Act
        record.setId(id);
        record.setUserId("user-2");
        record.setDate(date);
        record.setTime(time);
        record.setType("Keluar");
        record.setVolume(0.0);
        record.setSource("Dialisis");

        // Assert
        assertThat(record.getId()).isEqualTo(id);
        assertThat(record.getUserId()).isEqualTo("user-2");
        assertThat(record.getDate()).isEqualTo(date);
        assertThat(record.getTime()).isEqualTo(time);
        assertThat(record.getType()).isEqualTo("Keluar");
        assertThat(record.getVolume()).isZero();
        assertThat(record.getSource()).isEqualTo("Dialisis");
    }
}

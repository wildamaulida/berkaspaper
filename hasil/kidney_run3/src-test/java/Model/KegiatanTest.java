package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class KegiatanTest {

    @Test
    void shouldGenerateId_whenCreatedWithoutValues() {
        // Act
        Kegiatan activity = new Kegiatan();

        // Assert
        assertThat(activity.getId()).isNotBlank();
        assertThat(activity.getStatus()).isNull();
    }

    @Test
    void shouldSetInitialStatusAndSuppliedValues_whenCreated() {
        // Arrange
        LocalDate date = LocalDate.of(2026, 4, 1);
        LocalTime start = LocalTime.of(8, 0);
        Duration duration = Duration.ofMinutes(45);

        // Act
        Kegiatan activity = new Kegiatan("user-1", "Berjalan", date, start, duration);

        // Assert
        assertThat(activity.getId()).isNotBlank();
        assertThat(activity.getUserId()).isEqualTo("user-1");
        assertThat(activity.getName()).isEqualTo("Berjalan");
        assertThat(activity.getDate()).isEqualTo(date);
        assertThat(activity.getStartTime()).isEqualTo(start);
        assertThat(activity.getDuration()).isEqualTo(duration);
        assertThat(activity.getStatus()).isEqualTo("Berlangsung");
    }

    @Test
    void shouldRetainUpdatedValuesAndTreatNotesAsCatatanAlias() {
        // Arrange
        Kegiatan activity = new Kegiatan();
        LocalDate date = LocalDate.of(2026, 4, 2);
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(9, 30);
        Duration duration = Duration.ofMinutes(30);

        // Act
        activity.setId("activity-1");
        activity.setUserId("user-2");
        activity.setName("Kontrol");
        activity.setDate(date);
        activity.setStartTime(start);
        activity.setEndTime(end);
        activity.setDuration(duration);
        activity.setStatus("Selesai");
        activity.setNotes("Catatan sehat");
        activity.setFeeling("Baik");

        // Assert
        assertThat(activity.getId()).isEqualTo("activity-1");
        assertThat(activity.getUserId()).isEqualTo("user-2");
        assertThat(activity.getName()).isEqualTo("Kontrol");
        assertThat(activity.getDate()).isEqualTo(date);
        assertThat(activity.getStartTime()).isEqualTo(start);
        assertThat(activity.getEndTime()).isEqualTo(end);
        assertThat(activity.getDuration()).isEqualTo(duration);
        assertThat(activity.getStatus()).isEqualTo("Selesai");
        assertThat(activity.getCatatan()).isEqualTo("Catatan sehat");
        assertThat(activity.getNotes()).isEqualTo("Catatan sehat");
        assertThat(activity.getFeeling()).isEqualTo("Baik");

        activity.setCatatan("Catatan diubah");
        assertThat(activity.getNotes()).isEqualTo("Catatan diubah");
    }
}

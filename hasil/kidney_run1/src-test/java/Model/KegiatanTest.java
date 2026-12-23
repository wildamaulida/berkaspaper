package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class KegiatanTest {

    @Test
    void shouldInitializeAnIdentifierAndInProgressStatus() {
        Kegiatan activity = new Kegiatan(
                "user-1", "Jalan pagi", LocalDate.of(2025, 2, 3), LocalTime.of(6, 30), Duration.ofMinutes(45));

        assertThat(UUID.fromString(activity.getId())).isNotNull();
        assertThat(activity.getUserId()).isEqualTo("user-1");
        assertThat(activity.getName()).isEqualTo("Jalan pagi");
        assertThat(activity.getDate()).isEqualTo(LocalDate.of(2025, 2, 3));
        assertThat(activity.getStartTime()).isEqualTo(LocalTime.of(6, 30));
        assertThat(activity.getDuration()).isEqualTo(Duration.ofMinutes(45));
        assertThat(activity.getStatus()).isEqualTo("Berlangsung");
    }

    @Test
    void shouldUpdateActivityFieldsAndKeepNotesAliasesInSync() {
        Kegiatan activity = new Kegiatan();
        LocalDate date = LocalDate.of(2025, 3, 4);
        LocalTime start = LocalTime.of(8, 10);
        LocalTime end = LocalTime.of(8, 40);
        Duration duration = Duration.ofMinutes(30);

        activity.setId("activity-1");
        activity.setUserId("user-2");
        activity.setName("Jalan sore");
        activity.setDate(date);
        activity.setStartTime(start);
        activity.setEndTime(end);
        activity.setDuration(duration);
        activity.setStatus("Selesai");
        activity.setNotes("jalan santai");
        activity.setFeeling("Baik");

        assertThat(activity.getId()).isEqualTo("activity-1");
        assertThat(activity.getUserId()).isEqualTo("user-2");
        assertThat(activity.getName()).isEqualTo("Jalan sore");
        assertThat(activity.getDate()).isEqualTo(date);
        assertThat(activity.getStartTime()).isEqualTo(start);
        assertThat(activity.getEndTime()).isEqualTo(end);
        assertThat(activity.getDuration()).isEqualTo(duration);
        assertThat(activity.getStatus()).isEqualTo("Selesai");
        assertThat(activity.getNotes()).isEqualTo("jalan santai");
        assertThat(activity.getCatatan()).isEqualTo("jalan santai");
        assertThat(activity.getFeeling()).isEqualTo("Baik");

        activity.setCatatan("istirahat cukup");

        assertThat(activity.getNotes()).isEqualTo("istirahat cukup");
    }
}

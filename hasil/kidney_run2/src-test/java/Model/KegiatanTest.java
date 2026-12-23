package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class KegiatanTest {

    @Test
    void shouldCreateActivityWithGeneratedIdAndInProgressStatus() {
        Kegiatan activity =
                new Kegiatan("user-1", "Walking", LocalDate.of(2026, 12, 22),
                        LocalTime.of(7, 0), Duration.ofMinutes(30));

        assertThat(activity.getId()).isNotBlank();
        assertThat(activity.getUserId()).isEqualTo("user-1");
        assertThat(activity.getName()).isEqualTo("Walking");
        assertThat(activity.getDate()).isEqualTo(LocalDate.of(2026, 12, 22));
        assertThat(activity.getStartTime()).isEqualTo(LocalTime.of(7, 0));
        assertThat(activity.getDuration()).isEqualTo(Duration.ofMinutes(30));
        assertThat(activity.getStatus()).isEqualTo("Berlangsung");
    }

    @Test
    void shouldInitializeIdWhenUsingDefaultConstructor() {
        assertThat(new Kegiatan().getId()).isNotBlank();
    }

    @Test
    void shouldUpdateAllActivityPropertiesAndNotesAlias() {
        Kegiatan activity = new Kegiatan();
        LocalDate date = LocalDate.of(2025, 1, 1);
        LocalTime start = LocalTime.of(8, 30);
        LocalTime end = LocalTime.of(9, 0);
        Duration duration = Duration.ZERO;

        activity.setId("activity-1");
        activity.setUserId("user-2");
        activity.setName("Exercise");
        activity.setDate(date);
        activity.setStartTime(start);
        activity.setEndTime(end);
        activity.setDuration(duration);
        activity.setStatus("Selesai");
        activity.setNotes("felt good");
        activity.setFeeling("senang");

        assertThat(activity.getId()).isEqualTo("activity-1");
        assertThat(activity.getUserId()).isEqualTo("user-2");
        assertThat(activity.getName()).isEqualTo("Exercise");
        assertThat(activity.getDate()).isEqualTo(date);
        assertThat(activity.getStartTime()).isEqualTo(start);
        assertThat(activity.getEndTime()).isEqualTo(end);
        assertThat(activity.getDuration()).isEqualTo(duration);
        assertThat(activity.getStatus()).isEqualTo("Selesai");
        assertThat(activity.getCatatan()).isEqualTo("felt good");
        assertThat(activity.getNotes()).isEqualTo("felt good");
        assertThat(activity.getFeeling()).isEqualTo("senang");
    }

    @Test
    void shouldKeepNotesAndCatatanAliasesInSync() {
        Kegiatan activity = new Kegiatan();

        activity.setCatatan("note");
        assertThat(activity.getNotes()).isEqualTo("note");

        activity.setNotes("updated");
        assertThat(activity.getCatatan()).isEqualTo("updated");
    }
}

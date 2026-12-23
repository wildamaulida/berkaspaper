package App;

import static org.assertj.core.api.Assertions.assertThat;

import HasilLab.LabResult;
import Model.CairanRecord;
import Model.Kegiatan;
import Model.MedicineReminder;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class UserDataTest {

    @Test
    void shouldInitializeAllCollectionsAsEmpty() {
        UserData data = new UserData();

        assertThat(data.getMedicineReminders()).isEmpty();
        assertThat(data.getDialysisReminders()).isEmpty();
        assertThat(data.getLabResults()).isEmpty();
        assertThat(data.getCairanRecords()).isEmpty();
        assertThat(data.getKegiatanRecords()).isEmpty();
    }

    @Test
    void shouldReturnTheCollectionsAssignedByEachSetter() {
        UserData data = new UserData();
        List<MedicineReminder> medicines = new ArrayList<>();
        List<String> dialysis = new ArrayList<>();
        List<LabResult> labs = new ArrayList<>();
        List<CairanRecord> fluids = new ArrayList<>();
        List<Kegiatan> activities = new ArrayList<>();
        medicines.add(new MedicineReminder("Obat", "08:00", "1"));
        dialysis.add("Senin");
        labs.add(new LabResult("Kreatinin", LocalDate.of(2025, 1, 1), 1, 2, 3, 4, 5, 6, null));
        fluids.add(new CairanRecord("u1", LocalDate.of(2025, 1, 1), LocalTime.NOON, "Masuk", 250, "Air", "CAPD"));
        activities.add(new Kegiatan("u1", "Jalan", LocalDate.of(2025, 1, 1), LocalTime.NOON,
                java.time.Duration.ofMinutes(30)));

        data.setMedicineReminders(medicines);
        data.setDialysisReminders(dialysis);
        data.setLabResults(labs);
        data.setCairanRecords(fluids);
        data.setKegiatanRecords(activities);

        assertThat(data.getMedicineReminders()).isSameAs(medicines).containsExactlyElementsOf(medicines);
        assertThat(data.getDialysisReminders()).isSameAs(dialysis).containsExactly("Senin");
        assertThat(data.getLabResults()).isSameAs(labs).containsExactlyElementsOf(labs);
        assertThat(data.getCairanRecords()).isSameAs(fluids).containsExactlyElementsOf(fluids);
        assertThat(data.getKegiatanRecords()).isSameAs(activities).containsExactlyElementsOf(activities);
    }
}

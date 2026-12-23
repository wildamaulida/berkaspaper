package App;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class UserDataTest {

    @Test
    void shouldInitializeIndependentEmptyCollections() {
        // Arrange
        UserData first = new UserData();
        UserData second = new UserData();

        // Assert
        assertThat(first.getMedicineReminders()).isEmpty();
        assertThat(first.getDialysisReminders()).isEmpty();
        assertThat(first.getLabResults()).isEmpty();
        assertThat(first.getCairanRecords()).isEmpty();
        assertThat(first.getKegiatanRecords()).isEmpty();
        assertThat(first.getMedicineReminders()).isNotSameAs(second.getMedicineReminders());
        assertThat(first.getDialysisReminders()).isNotSameAs(second.getDialysisReminders());
    }

    @Test
    void shouldRetainListsAssignedToEachDataCategory() {
        // Arrange
        UserData data = new UserData();
        List<Model.MedicineReminder> medicines = List.of(new Model.MedicineReminder("Obat", "08:00", "daily"));
        List<String> dialysis = List.of("Senin");
        List<HasilLab.LabResult> labs = List.of(new HasilLab.LabResult());
        List<Model.CairanRecord> fluids = List.of(new Model.CairanRecord());
        List<Model.Kegiatan> activities = List.of(new Model.Kegiatan());

        // Act
        data.setMedicineReminders(medicines);
        data.setDialysisReminders(dialysis);
        data.setLabResults(labs);
        data.setCairanRecords(fluids);
        data.setKegiatanRecords(activities);

        // Assert
        assertThat(data.getMedicineReminders()).isSameAs(medicines);
        assertThat(data.getDialysisReminders()).isSameAs(dialysis);
        assertThat(data.getLabResults()).isSameAs(labs);
        assertThat(data.getCairanRecords()).isSameAs(fluids);
        assertThat(data.getKegiatanRecords()).isSameAs(activities);
    }
}

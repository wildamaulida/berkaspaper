package App;

import static org.assertj.core.api.Assertions.assertThat;

import HasilLab.LabResult;
import Model.CairanRecord;
import Model.Kegiatan;
import Model.MedicineReminder;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class UserDataTest {

    @Test
    void shouldInitializeEveryCollectionAsEmpty() {
        UserData data = new UserData();

        assertThat(data.getMedicineReminders()).isEmpty();
        assertThat(data.getDialysisReminders()).isEmpty();
        assertThat(data.getLabResults()).isEmpty();
        assertThat(data.getCairanRecords()).isEmpty();
        assertThat(data.getKegiatanRecords()).isEmpty();
    }

    @Test
    void shouldRetainListsPassedToEverySetter() {
        UserData data = new UserData();
        List<MedicineReminder> medicines = new ArrayList<>();
        List<String> dialysis = new ArrayList<>();
        List<LabResult> labs = new ArrayList<>();
        List<CairanRecord> fluids = new ArrayList<>();
        List<Kegiatan> activities = new ArrayList<>();

        data.setMedicineReminders(medicines);
        data.setDialysisReminders(dialysis);
        data.setLabResults(labs);
        data.setCairanRecords(fluids);
        data.setKegiatanRecords(activities);

        assertThat(data.getMedicineReminders()).isSameAs(medicines);
        assertThat(data.getDialysisReminders()).isSameAs(dialysis);
        assertThat(data.getLabResults()).isSameAs(labs);
        assertThat(data.getCairanRecords()).isSameAs(fluids);
        assertThat(data.getKegiatanRecords()).isSameAs(activities);
    }
}

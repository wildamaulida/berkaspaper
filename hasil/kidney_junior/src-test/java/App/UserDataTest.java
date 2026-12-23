package App;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import HasilLab.LabResult;
import Model.CairanRecord;
import Model.Kegiatan;
import Model.MedicineReminder;

public class UserDataTest {
    @Test
    void testDefaultListKosong() {
        UserData d = new UserData();

        assertNotNull(d.getMedicineReminders());
        assertTrue(d.getMedicineReminders().isEmpty());
        assertNotNull(d.getDialysisReminders());
        assertTrue(d.getDialysisReminders().isEmpty());
        assertNotNull(d.getLabResults());
        assertTrue(d.getLabResults().isEmpty());
        assertNotNull(d.getCairanRecords());
        assertTrue(d.getCairanRecords().isEmpty());
        assertNotNull(d.getKegiatanRecords());
        assertTrue(d.getKegiatanRecords().isEmpty());
    }

    @Test
    void testSetterGetter() {
        UserData d = new UserData();
        List<MedicineReminder> obat = new ArrayList<>();
        List<String> dialisis = new ArrayList<>();
        List<LabResult> lab = new ArrayList<>();
        List<CairanRecord> cairan = new ArrayList<>();
        List<Kegiatan> kegiatan = new ArrayList<>();

        d.setMedicineReminders(obat);
        d.setDialysisReminders(dialisis);
        d.setLabResults(lab);
        d.setCairanRecords(cairan);
        d.setKegiatanRecords(kegiatan);

        assertSame(obat, d.getMedicineReminders());
        assertSame(dialisis, d.getDialysisReminders());
        assertSame(lab, d.getLabResults());
        assertSame(cairan, d.getCairanRecords());
        assertSame(kegiatan, d.getKegiatanRecords());
    }
}

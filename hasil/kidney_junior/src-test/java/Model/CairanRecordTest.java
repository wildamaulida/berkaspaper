package Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import org.junit.jupiter.api.Test;

public class CairanRecordTest {
    @Test
    void testGetterSetter() {
        UUID id = UUID.randomUUID();
        LocalDate tgl = LocalDate.of(2026, 5, 10);
        LocalTime jam = LocalTime.of(9, 15);

        CairanRecord rec = new CairanRecord();
        rec.setId(id);
        rec.setUserId("peserta123");
        rec.setDate(tgl);
        rec.setTime(jam);
        rec.setType("Masuk");
        rec.setVolume(250.5);
        rec.setSource("Air putih");

        assertEquals(id, rec.getId());
        assertEquals("peserta123", rec.getUserId());
        assertEquals(tgl, rec.getDate());
        assertEquals(jam, rec.getTime());
        assertEquals("Masuk", rec.getType());
        assertEquals(250.5, rec.getVolume(), 0.001);
        assertEquals("Air putih", rec.getSource());
    }

    @Test
    void testConstructorLengkap() {
        LocalDate tgl = LocalDate.of(2026, 5, 11);
        LocalTime jam = LocalTime.of(14, 0);

        CairanRecord rec = new CairanRecord("peserta123", tgl, jam, "Keluar", 300.0, "Urine", "CAPD");

        assertNotNull(rec.getId());
        assertEquals("peserta123", rec.getUserId());
        assertEquals(tgl, rec.getDate());
        assertEquals(jam, rec.getTime());
        assertEquals("Keluar", rec.getType());
        assertEquals(300.0, rec.getVolume(), 0.001);
        assertEquals("Urine", rec.getSource());
        assertEquals("CAPD", rec.getTreatmentType());
    }

    @Test
    void testIdSelaluBeda() {
        assertNotEquals(new CairanRecord().getId(), new CairanRecord().getId());
    }
}

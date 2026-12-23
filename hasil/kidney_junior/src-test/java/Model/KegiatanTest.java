package Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;

public class KegiatanTest {

    @Test
    void testConstructorDefaultId() {
        Kegiatan k = new Kegiatan();

        assertNotNull(k.getId());
        assertFalse(k.getId().isEmpty());
    }

    @Test
    void testConstructorLengkap() {
        LocalDate tgl = LocalDate.of(2026, 6, 1);
        LocalTime mulai = LocalTime.of(10, 0);
        Duration durasi = Duration.ofMinutes(45);

        Kegiatan k = new Kegiatan("peserta28", "Kontrol Rutin", tgl, mulai, durasi);

        assertNotNull(k.getId());
        assertEquals("peserta28", k.getUserId());
        assertEquals("Kontrol Rutin", k.getName());
        assertEquals(tgl, k.getDate());
        assertEquals(mulai, k.getStartTime());
        assertEquals(durasi, k.getDuration());
        assertEquals("Berlangsung", k.getStatus());
    }

    @Test
    void testSetterGetterDanNotesAlias() {
        Kegiatan k = new Kegiatan();
        LocalTime selesai = LocalTime.of(11, 15);

        k.setId("keg-99");
        k.setEndTime(selesai);
        k.setStatus("Selesai");
        k.setFeeling("Baik");
        k.setNotes("Bawa hasil lab");

        assertEquals("keg-99", k.getId());
        assertEquals(selesai, k.getEndTime());
        assertEquals("Selesai", k.getStatus());
        assertEquals("Baik", k.getFeeling());
        assertEquals("Bawa hasil lab", k.getCatatan());
        assertEquals("Bawa hasil lab", k.getNotes());

        k.setCatatan("Update catatan");
        assertEquals("Update catatan", k.getNotes());
    }
}

package Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class DailyCairanSummaryTest {

    // getSelisihFormatted pakai String.format("%.2f"), hasilnya ikut locale komputer
    // (600.00 atau 600,00), jadi expected-nya dibuat dengan format yang sama
    private String format(double angka) {
        return String.format("%.2f", angka);
    }

    @Test
    void testGetterDanSelisihDefault() {
        LocalDate tgl = LocalDate.of(2026, 5, 10);
        DailyCairanSummary s = new DailyCairanSummary(tgl, 1500.0, 900.0);

        assertEquals(tgl, s.getDate());
        assertEquals(1500.0, s.getTotalMasuk());
        assertEquals(900.0, s.getTotalKeluar());
        assertEquals(600.0, s.getSelisih(), 0.001);
        assertEquals(format(600.0), s.getSelisihFormatted());
    }

    @Test
    void testSelisihDefaultNegatif() {
        DailyCairanSummary s = new DailyCairanSummary(LocalDate.of(2026, 5, 10), 500.0, 900.0);

        assertEquals(-400.0, s.getSelisih(), 0.001);
    }

    @Test
    void testHemodialisisNaN() {
        DailyCairanSummary s = new DailyCairanSummary(LocalDate.of(2026, 5, 11), 2000.0, 500.0, "Hemodialisis");
        assertTrue(Double.isNaN(s.getSelisih()));
        assertEquals("-", s.getSelisihFormatted());
    }

    @Test
    void testCapdDanTransplantasi() {
        LocalDate tgl = LocalDate.of(2026, 5, 12);

        DailyCairanSummary capdAdaOutput = new DailyCairanSummary(tgl, 1800.0, 1200.0, "CAPD");
        assertEquals(600.0, capdAdaOutput.getSelisih(), 0.001);
        assertEquals(format(600.0), capdAdaOutput.getSelisihFormatted());

        DailyCairanSummary capdKosong = new DailyCairanSummary(tgl, 1800.0, 0.0, "CAPD");
        assertTrue(Double.isNaN(capdKosong.getSelisih()));
        assertEquals("-", capdKosong.getSelisihFormatted());

        DailyCairanSummary transplant = new DailyCairanSummary(tgl, 1200.0, 800.0, "Transplantasi");
        assertEquals(400.0, transplant.getSelisih(), 0.001);

        DailyCairanSummary transplantKosong = new DailyCairanSummary(tgl, 1200.0, 0.0, "Transplantasi");
        assertTrue(Double.isNaN(transplantKosong.getSelisih()));
    }

    @Test
    void testTreatmentLainPakaiDefault() {
        DailyCairanSummary s = new DailyCairanSummary(LocalDate.of(2026, 5, 13), 1000.0, 250.0, "Lainnya");

        assertEquals(750.0, s.getSelisih(), 0.001);
    }
}

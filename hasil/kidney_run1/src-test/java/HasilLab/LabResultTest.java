package HasilLab;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class LabResultTest {

    @Test
    void shouldInitializeAndExposeAllLaboratoryValues() {
        LocalDate testDate = LocalDate.of(2025, 2, 3);
        LabResult result = new LabResult("Pemeriksaan rutin", testDate, 21, 1.4, 4.2, 8.8, 12.5, 30, "lab.pdf");

        assertThat(result.getJudul()).isEqualTo("Pemeriksaan rutin");
        assertThat(result.getTanggal()).isEqualTo(testDate);
        assertThat(result.getUreum()).isEqualTo(21);
        assertThat(result.getKreatinin()).isEqualTo(1.4);
        assertThat(result.getAlbumin()).isEqualTo(4.2);
        assertThat(result.getKalsium()).isEqualTo(8.8);
        assertThat(result.getHemoglobin()).isEqualTo(12.5);
        assertThat(result.getVitD()).isEqualTo(30);
        assertThat(result.getPdfPath()).isEqualTo("lab.pdf");
        assertThat(result.getTanggalInput()).isNotNull();
    }

    @Test
    void shouldAllowLaboratoryValuesToBeUpdated() {
        LabResult result = new LabResult();
        LocalDate testDate = LocalDate.of(2025, 3, 4);
        LocalDate inputDate = LocalDate.of(2025, 3, 5);

        result.setJudul("Hasil lanjutan");
        result.setTanggal(testDate);
        result.setUreum(17);
        result.setKreatinin(1.1);
        result.setAlbumin(4);
        result.setKalsium(9);
        result.setHemoglobin(13);
        result.setVitD(25);
        result.setPdfPath("updated.pdf");
        result.setTanggalInput(inputDate);

        assertThat(result.getJudul()).isEqualTo("Hasil lanjutan");
        assertThat(result.getTanggal()).isEqualTo(testDate);
        assertThat(result.getUreum()).isEqualTo(17);
        assertThat(result.getKreatinin()).isEqualTo(1.1);
        assertThat(result.getAlbumin()).isEqualTo(4);
        assertThat(result.getKalsium()).isEqualTo(9);
        assertThat(result.getHemoglobin()).isEqualTo(13);
        assertThat(result.getVitD()).isEqualTo(25);
        assertThat(result.getPdfPath()).isEqualTo("updated.pdf");
        assertThat(result.getTanggalInput()).isEqualTo(inputDate);
    }

    @Test
    void shouldCopyEveryResultField() {
        LabResult source = new LabResult("Asal", LocalDate.of(2025, 1, 2), 1, 2, 3, 4, 5, 6, "source.pdf");
        source.setTanggalInput(LocalDate.of(2025, 1, 3));
        LabResult target = new LabResult();

        target.copyFrom(source);

        assertThat(target.getJudul()).isEqualTo("Asal");
        assertThat(target.getTanggal()).isEqualTo(LocalDate.of(2025, 1, 2));
        assertThat(target.getUreum()).isEqualTo(1);
        assertThat(target.getKreatinin()).isEqualTo(2);
        assertThat(target.getAlbumin()).isEqualTo(3);
        assertThat(target.getKalsium()).isEqualTo(4);
        assertThat(target.getHemoglobin()).isEqualTo(5);
        assertThat(target.getVitD()).isEqualTo(6);
        assertThat(target.getPdfPath()).isEqualTo("source.pdf");
        assertThat(target.getTanggalInput()).isEqualTo(LocalDate.of(2025, 1, 3));
    }
}

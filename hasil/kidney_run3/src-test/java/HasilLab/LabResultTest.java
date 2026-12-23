package HasilLab;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class LabResultTest {

    @Test
    void shouldInitializeEveryLabField_whenCreatedWithValues() {
        // Arrange
        LocalDate testDate = LocalDate.of(2026, 5, 12);

        // Act
        LabResult result = new LabResult("Panel", testDate, 30.0, 1.2, 4.1, 8.5, 12.0, 25.0, "panel.pdf");

        // Assert
        assertThat(result.getJudul()).isEqualTo("Panel");
        assertThat(result.getTanggal()).isEqualTo(testDate);
        assertThat(result.getUreum()).isEqualTo(30.0);
        assertThat(result.getKreatinin()).isEqualTo(1.2);
        assertThat(result.getAlbumin()).isEqualTo(4.1);
        assertThat(result.getKalsium()).isEqualTo(8.5);
        assertThat(result.getHemoglobin()).isEqualTo(12.0);
        assertThat(result.getVitD()).isEqualTo(25.0);
        assertThat(result.getPdfPath()).isEqualTo("panel.pdf");
        assertThat(result.getTanggalInput()).isNotNull();
    }

    @Test
    void shouldSetAndReturnEveryLabField() {
        // Arrange
        LabResult result = new LabResult();
        LocalDate testDate = LocalDate.of(2026, 5, 13);
        LocalDate inputDate = LocalDate.of(2026, 5, 14);

        // Act
        result.setJudul("Kontrol");
        result.setTanggal(testDate);
        result.setUreum(0.0);
        result.setKreatinin(-1.0);
        result.setAlbumin(3.0);
        result.setKalsium(9.0);
        result.setHemoglobin(13.0);
        result.setVitD(40.0);
        result.setPdfPath("updated.pdf");
        result.setTanggalInput(inputDate);

        // Assert
        assertThat(result.getJudul()).isEqualTo("Kontrol");
        assertThat(result.getTanggal()).isEqualTo(testDate);
        assertThat(result.getUreum()).isZero();
        assertThat(result.getKreatinin()).isEqualTo(-1.0);
        assertThat(result.getAlbumin()).isEqualTo(3.0);
        assertThat(result.getKalsium()).isEqualTo(9.0);
        assertThat(result.getHemoglobin()).isEqualTo(13.0);
        assertThat(result.getVitD()).isEqualTo(40.0);
        assertThat(result.getPdfPath()).isEqualTo("updated.pdf");
        assertThat(result.getTanggalInput()).isEqualTo(inputDate);
    }

    @Test
    void shouldCopyEveryFieldFromAnotherLabResult() {
        // Arrange
        LocalDate testDate = LocalDate.of(2026, 5, 15);
        LocalDate inputDate = LocalDate.of(2026, 5, 16);
        LabResult source = new LabResult("Panel", testDate, 31.0, 1.3, 4.2, 8.6, 12.1, 26.0, "source.pdf");
        source.setTanggalInput(inputDate);
        LabResult target = new LabResult();

        // Act
        target.copyFrom(source);

        // Assert
        assertThat(target.getJudul()).isEqualTo("Panel");
        assertThat(target.getTanggal()).isEqualTo(testDate);
        assertThat(target.getUreum()).isEqualTo(31.0);
        assertThat(target.getKreatinin()).isEqualTo(1.3);
        assertThat(target.getAlbumin()).isEqualTo(4.2);
        assertThat(target.getKalsium()).isEqualTo(8.6);
        assertThat(target.getHemoglobin()).isEqualTo(12.1);
        assertThat(target.getVitD()).isEqualTo(26.0);
        assertThat(target.getPdfPath()).isEqualTo("source.pdf");
        assertThat(target.getTanggalInput()).isEqualTo(inputDate);
    }
}

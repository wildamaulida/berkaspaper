package HasilLab;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class LabResultTest {

    @Test
    void shouldLeaveFieldsAtDefaultsWithNoArgumentConstructor() {
        LabResult result = new LabResult();

        assertThat(result.getJudul()).isNull();
        assertThat(result.getTanggal()).isNull();
        assertThat(result.getUreum()).isZero();
        assertThat(result.getKreatinin()).isZero();
        assertThat(result.getAlbumin()).isZero();
        assertThat(result.getKalsium()).isZero();
        assertThat(result.getHemoglobin()).isZero();
        assertThat(result.getVitD()).isZero();
        assertThat(result.getPdfPath()).isNull();
        assertThat(result.getTanggalInput()).isNull();
    }

    @Test
    void shouldStoreConstructorValuesAndSetInputDate() {
        LocalDate resultDate = LocalDate.of(2026, 12, 1);
        LabResult result =
                new LabResult("Monthly panel", resultDate, 20.5, 1.1, 4.2, 8.7, 12.4, 30.0, "panel.pdf");

        assertThat(result.getJudul()).isEqualTo("Monthly panel");
        assertThat(result.getTanggal()).isEqualTo(resultDate);
        assertThat(result.getUreum()).isEqualTo(20.5);
        assertThat(result.getKreatinin()).isEqualTo(1.1);
        assertThat(result.getAlbumin()).isEqualTo(4.2);
        assertThat(result.getKalsium()).isEqualTo(8.7);
        assertThat(result.getHemoglobin()).isEqualTo(12.4);
        assertThat(result.getVitD()).isEqualTo(30.0);
        assertThat(result.getPdfPath()).isEqualTo("panel.pdf");
        assertThat(result.getTanggalInput()).isNotNull();
    }

    @Test
    void shouldUpdateEveryLabResultField() {
        LabResult result = new LabResult();
        LocalDate resultDate = LocalDate.of(2025, 2, 28);
        LocalDate inputDate = LocalDate.of(2025, 3, 1);

        result.setJudul("Follow-up");
        result.setTanggal(resultDate);
        result.setUreum(14.0);
        result.setKreatinin(0.9);
        result.setAlbumin(3.8);
        result.setKalsium(9.1);
        result.setHemoglobin(13.2);
        result.setVitD(22.0);
        result.setPdfPath("follow-up.pdf");
        result.setTanggalInput(inputDate);

        assertThat(result.getJudul()).isEqualTo("Follow-up");
        assertThat(result.getTanggal()).isEqualTo(resultDate);
        assertThat(result.getUreum()).isEqualTo(14.0);
        assertThat(result.getKreatinin()).isEqualTo(0.9);
        assertThat(result.getAlbumin()).isEqualTo(3.8);
        assertThat(result.getKalsium()).isEqualTo(9.1);
        assertThat(result.getHemoglobin()).isEqualTo(13.2);
        assertThat(result.getVitD()).isEqualTo(22.0);
        assertThat(result.getPdfPath()).isEqualTo("follow-up.pdf");
        assertThat(result.getTanggalInput()).isEqualTo(inputDate);
    }

    @Test
    void shouldCopyEveryValueFromAnotherResult() {
        LabResult source = new LabResult();
        source.setJudul("Copied panel");
        source.setTanggal(LocalDate.of(2024, 2, 29));
        source.setUreum(11.0);
        source.setKreatinin(0.8);
        source.setAlbumin(4.0);
        source.setKalsium(8.5);
        source.setHemoglobin(12.0);
        source.setVitD(25.0);
        source.setPdfPath("copied.pdf");
        source.setTanggalInput(LocalDate.of(2024, 3, 1));
        LabResult target = new LabResult();

        target.copyFrom(source);

        assertThat(target.getJudul()).isEqualTo("Copied panel");
        assertThat(target.getTanggal()).isEqualTo(LocalDate.of(2024, 2, 29));
        assertThat(target.getUreum()).isEqualTo(11.0);
        assertThat(target.getKreatinin()).isEqualTo(0.8);
        assertThat(target.getAlbumin()).isEqualTo(4.0);
        assertThat(target.getKalsium()).isEqualTo(8.5);
        assertThat(target.getHemoglobin()).isEqualTo(12.0);
        assertThat(target.getVitD()).isEqualTo(25.0);
        assertThat(target.getPdfPath()).isEqualTo("copied.pdf");
        assertThat(target.getTanggalInput()).isEqualTo(LocalDate.of(2024, 3, 1));
    }
}

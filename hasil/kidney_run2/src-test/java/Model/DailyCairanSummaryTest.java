package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DailyCairanSummaryTest {

    @Test
    void shouldCalculateDifferenceForLegacyConstructor() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 400.0, 125.0);

        assertThat(summary.getDate()).isEqualTo(LocalDate.of(2026, 12, 22));
        assertThat(summary.getTotalMasuk()).isEqualTo(400.0);
        assertThat(summary.getTotalKeluar()).isEqualTo(125.0);
        assertThat(summary.getSelisih()).isEqualTo(275.0);
    }

    @ParameterizedTest
    @CsvSource({"CAPD, 150.0", "Transplantasi, 150.0"})
    void shouldCalculateDifferenceWhenTreatmentHasOutput(String treatment, double expected) {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 250.0, 100.0, treatment);

        assertThat(summary.getSelisih()).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"CAPD", "Transplantasi", "Hemodialisis"})
    void shouldReturnNoDifferenceWhenTreatmentHasNoOutput(String treatment) {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 250.0, 0.0, treatment);

        assertThat(summary.getSelisih()).isNaN();
        assertThat(summary.getSelisihFormatted()).isEqualTo("-");
    }

    @Test
    void shouldReturnNoDifferenceForCapdWithZeroOutput() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 250.0, 0.0, "CAPD");

        assertThat(summary.getSelisih()).isNaN();
    }

    @Test
    void shouldReturnNoDifferenceForTransplantWithZeroOutput() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 250.0, 0.0, "Transplantasi");

        assertThat(summary.getSelisih()).isNaN();
    }

    @Test
    void shouldCalculateDifferenceForUnrecognizedTreatment() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 25.0, 40.0, "Other");

        assertThat(summary.getSelisih()).isEqualTo(-15.0);
    }

    @Test
    void shouldCalculateDifferenceForUnrecognizedTreatmentWhenOutputIsZero() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 25.0, 0.0, "Other");

        assertThat(summary.getSelisih()).isEqualTo(25.0);
    }

    @Test
    void shouldCalculateDifferenceWhenTreatmentIsNull() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2026, 12, 22), 25.0, 10.0, null);

        assertThat(summary.getSelisih()).isEqualTo(15.0);
    }

    @Test
    void shouldFormatDifferenceWithTwoDecimalPlaces() {
        Locale originalLocale = Locale.getDefault();
        try {
            Locale.setDefault(Locale.US);
            DailyCairanSummary summary =
                    new DailyCairanSummary(LocalDate.of(2026, 12, 22), 10.0, 6.5);

            assertThat(summary.getSelisihFormatted()).isEqualTo("3.50");
        } finally {
            Locale.setDefault(originalLocale);
        }
    }
}

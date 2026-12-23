package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class DailyCairanSummaryTest {

    @Test
    void shouldCalculateDifferenceForDefaultTreatment() {
        DailyCairanSummary summary = new DailyCairanSummary(LocalDate.of(2025, 1, 2), 125.5, 20.25);
        Locale originalLocale = Locale.getDefault();
        Locale.setDefault(Locale.US);

        try {
            assertThat(summary.getDate()).isEqualTo(LocalDate.of(2025, 1, 2));
            assertThat(summary.getTotalMasuk()).isEqualTo(125.5);
            assertThat(summary.getTotalKeluar()).isEqualTo(20.25);
            assertThat(summary.getSelisih()).isEqualTo(105.25);
            assertThat(summary.getSelisihFormatted()).isEqualTo("105.25");
        } finally {
            Locale.setDefault(originalLocale);
        }
    }

    @Test
    void shouldHideDifferenceForHemodialysis() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2025, 1, 2), 125.5, 20.25, "Hemodialisis");

        assertThat(summary.getSelisih()).isNaN();
        assertThat(summary.getSelisihFormatted()).isEqualTo("-");
    }

    @Test
    void shouldUseTheDefaultDifferenceForUnknownTreatment() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2025, 1, 2), 100, 0, "Other");

        assertThat(summary.getSelisih()).isEqualTo(100);
    }

    @Test
    void shouldSubtractOutputWhenCapdHasPositiveOutput() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2025, 1, 2), 100, 25, "CAPD");

        assertThat(summary.getSelisih()).isEqualTo(75);
    }

    @Test
    void shouldHideDifferenceWhenCapdHasNoOutput() {
        DailyCairanSummary summary =
                new DailyCairanSummary(LocalDate.of(2025, 1, 2), 100, 0, "CAPD");

        assertThat(summary.getSelisih()).isNaN();
        assertThat(summary.getSelisihFormatted()).isEqualTo("-");
    }

    @ParameterizedTest
    @ValueSource(strings = {"CAPD", "Transplantasi"})
    void shouldOnlyCalculateDifferenceWhenOutputExists(String treatment) {
        DailyCairanSummary withOutput =
                new DailyCairanSummary(LocalDate.of(2025, 1, 2), 100, 25, treatment);
        DailyCairanSummary withoutOutput =
                new DailyCairanSummary(LocalDate.of(2025, 1, 2), 100, 0, treatment);

        assertThat(withOutput.getSelisih()).isEqualTo(75);
        assertThat(withoutOutput.getSelisih()).isNaN();
        assertThat(withoutOutput.getSelisihFormatted()).isEqualTo("-");
    }
}

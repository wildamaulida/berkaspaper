package Model;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.Locale;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DailyCairanSummaryTest {

    private static final LocalDate DATE = LocalDate.of(2026, 1, 2);

    @ParameterizedTest
    @MethodSource("treatmentSummaries")
    void shouldCalculateAndFormatDifferenceForTreatment(
            DailyCairanSummary summary,
            double expectedMasuk,
            double expectedKeluar,
            double expectedDifference,
            String expectedFormatted) {
        // Act / Assert
        assertThat(summary.getDate()).isEqualTo(DATE);
        assertThat(summary.getTotalMasuk()).isEqualTo(expectedMasuk);
        assertThat(summary.getTotalKeluar()).isEqualTo(expectedKeluar);
        if (Double.isNaN(expectedDifference)) {
            assertThat(summary.getSelisih()).isNaN();
        } else {
            assertThat(summary.getSelisih()).isEqualTo(expectedDifference);
        }
        assertThat(summary.getSelisihFormatted()).isEqualTo(expectedFormatted);
    }

    @Test
    void shouldReturnNoDifference_whenCapdHasNoOutput() {
        // Arrange
        DailyCairanSummary summary = summary(1200, 0, "CAPD");

        // Act / Assert
        assertThat(summary.getSelisih()).isNaN();
        assertThat(summary.getSelisihFormatted()).isEqualTo("-");
    }

    private static Stream<Arguments> treatmentSummaries() {
        return Stream.of(
                Arguments.of(summary(1200, 350, "Hemodialisis"), 1200.0, 350.0, Double.NaN, "-"),
                Arguments.of(summary(1200, 350, "CAPD"), 1200.0, 350.0, 850.0, format(850.0)),
                Arguments.of(summary(1200, 0, "CAPD"), 1200.0, 0.0, Double.NaN, "-"),
                Arguments.of(summary(1000, 250, "Transplantasi"), 1000.0, 250.0, 750.0, format(750.0)),
                Arguments.of(summary(1000, 0, "Transplantasi"), 1000.0, 0.0, Double.NaN, "-"),
                Arguments.of(summary(1100, 100, "Other"), 1100.0, 100.0, 1000.0, format(1000.0)),
                Arguments.of(new DailyCairanSummary(DATE, 1100, 100), 1100.0, 100.0, 1000.0, format(1000.0)));
    }

    private static DailyCairanSummary summary(double masuk, double keluar, String treatment) {
        return new DailyCairanSummary(DATE, masuk, keluar, treatment);
    }

    private static String format(double value) {
        return String.format(Locale.getDefault(), "%.2f", value);
    }
}

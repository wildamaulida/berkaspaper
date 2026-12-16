package com.thealgorithms.conversions;

import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

final class UnitsConverterTest {
    @Test
    void shouldGenerateInverseAndTransitiveAffineConversions() {
        UnitsConverter converter = new UnitsConverter(Map.ofEntries(
            entry(Pair.of("A", "B"), new AffineConverter(2.0, 3.0)),
            entry(Pair.of("B", "C"), new AffineConverter(4.0, 5.0))));
        assertThat(converter.convert("A", "B", 2.0)).isEqualTo(7.0);
        assertThat(converter.convert("B", "A", 7.0)).isEqualTo(2.0);
        assertThat(converter.convert("A", "C", 2.0)).isEqualTo(33.0);
        assertThat(converter.availableUnits()).containsExactlyInAnyOrder("A", "B", "C");
    }

    @Test
    void shouldReportSameUnitAndMissingConversions() {
        UnitsConverter converter = new UnitsConverter(Map.of(
            Pair.of("Celsius", "Fahrenheit"), new AffineConverter(1.8, 32.0)));
        assertThatThrownBy(() -> converter.convert("Celsius", "Celsius", 1.0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("inputUnit must be different from outputUnit.");
        assertThatThrownBy(() -> converter.convert("Celsius", "Kelvin", 1.0))
            .isInstanceOf(NoSuchElementException.class).hasMessage("No converter for: (Celsius,Kelvin)");
    }

    @Test
    void shouldBuildAnEmptyConverterWithoutUnits() {
        UnitsConverter converter = new UnitsConverter(Map.of());
        assertThat(converter.availableUnits()).isEmpty();
        assertThatThrownBy(() -> converter.convert("A", "B", 1.0))
            .isInstanceOf(NoSuchElementException.class);
    }
}

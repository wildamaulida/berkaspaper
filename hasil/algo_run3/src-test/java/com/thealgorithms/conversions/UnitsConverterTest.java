package com.thealgorithms.conversions;

import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

class UnitsConverterTest {

    @Test
    void derivesInverseAndTransitiveConversions() {
        UnitsConverter converter = new UnitsConverter(Map.ofEntries(
            entry(Pair.of("A", "B"), new AffineConverter(2, 1)),
            entry(Pair.of("B", "C"), new AffineConverter(3, 4))
        ));
        assertThat(converter.convert("A", "B", 5)).isEqualTo(11.0);
        assertThat(converter.convert("B", "A", 11)).isEqualTo(5.0);
        assertThat(converter.convert("A", "C", 5)).isEqualTo(37.0);
        assertThat(converter.availableUnits()).containsExactlyInAnyOrder("A", "B", "C");
    }

    @Test
    void rejectsSameUnitAndMissingConversions() {
        UnitsConverter converter = new UnitsConverter(Map.of(Pair.of("A", "B"), new AffineConverter(1, 0)));
        assertThatThrownBy(() -> converter.convert("A", "A", 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> converter.convert("A", "C", 1)).isInstanceOf(NoSuchElementException.class);
    }
}

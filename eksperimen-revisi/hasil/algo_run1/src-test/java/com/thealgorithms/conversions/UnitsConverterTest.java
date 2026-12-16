package com.thealgorithms.conversions;

import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.Map;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

class UnitsConverterTest {
    @Test
    void buildsInverseAndTransitiveConversions() {
        UnitsConverter converter = new UnitsConverter(Map.ofEntries(
            entry(Pair.of("a", "b"), new AffineConverter(2, 1)),
            entry(Pair.of("b", "c"), new AffineConverter(3, 4))));
        assertThat(converter.convert("a", "b", 5)).isEqualTo(11);
        assertThat(converter.convert("b", "a", 11)).isEqualTo(5);
        assertThat(converter.convert("a", "c", 5)).isEqualTo(37);
        assertThat(converter.availableUnits()).containsExactlyInAnyOrder("a", "b", "c");
    }

    @Test
    void rejectsSameOrUnavailableUnits() {
        UnitsConverter converter = new UnitsConverter(Map.of(Pair.of("a", "b"), new AffineConverter(1, 0)));
        assertThatIllegalArgumentException().isThrownBy(() -> converter.convert("a", "a", 1));
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(() -> converter.convert("a", "c", 1));
    }
}

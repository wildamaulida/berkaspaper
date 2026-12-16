package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class AnytoAnyTest {
    @Test
    void shouldConvertAcrossSmallBasesAndRoundTrip() {
        assertThat(AnytoAny.convertBase(1011, 2, 10)).isEqualTo(11);
        assertThat(AnytoAny.convertBase(42, 10, 8)).isEqualTo(52);
        for (int base = 2; base <= 10; base++) {
            int sourceBase = base;
            assertThat(AnytoAny.convertBase(123, 10, base))
                .satisfies(converted -> assertThat(AnytoAny.convertBase(converted, sourceBase, 10)).isEqualTo(123));
        }
    }

    @Test
    void shouldRejectUnsupportedBasesWithExactMessage() {
        assertThatThrownBy(() -> AnytoAny.convertBase(10, 1, 2))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Bases must be between 2 and 10.");
        assertThatThrownBy(() -> AnytoAny.convertBase(10, 2, 11))
            .isInstanceOf(IllegalArgumentException.class);
    }
}

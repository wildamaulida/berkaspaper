package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class DecimalToAnyBaseTest {
    @Test
    void shouldMatchJdkRadixFormattingForNonnegativeValues() {
        for (int base = 2; base <= 36; base++) {
            for (int value : new int[] {0, 1, 31, 255, 123456}) {
                assertThat(DecimalToAnyBase.convertToAnyBase(value, base))
                    .isEqualTo(Integer.toString(value, base).toUpperCase());
            }
        }
    }

    @Test
    void shouldRejectBasesOutsideTheSupportedRangeWithExactMessage() {
        assertThatThrownBy(() -> DecimalToAnyBase.convertToAnyBase(10, 1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Base must be between 2 and 36");
        assertThatThrownBy(() -> DecimalToAnyBase.convertToAnyBase(10, 37))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Base must be between 2 and 36");
    }
}

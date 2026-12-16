package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

final class DecimalToHexadecimalTest {
    @Test
    void shouldMatchJdkHexadecimalFormattingAcrossSignedIntegerRange() {
        for (int value : new int[] {0, 1, 15, 16, 255, Integer.MAX_VALUE, Integer.MIN_VALUE, -1}) {
            assertThat(DecimalToHexadecimal.decToHex(value)).isEqualTo(Integer.toHexString(value));
        }
    }
}

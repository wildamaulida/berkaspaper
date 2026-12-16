package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class LowestSetBitTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 8, 4095, -1, -2, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void isolateAndClearMatchJdkBitIdentities(int value) {
        assertThat(LowestSetBit.isolateLowestSetBit(value)).isEqualTo(value & -value);
        assertThat(LowestSetBit.clearLowestSetBit(value)).isEqualTo(value & (value - 1));
    }

    @Test
    void checksEverySmallSignedValue() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            assertThat(LowestSetBit.isolateLowestSetBit(value)).isEqualTo(value & -value);
            assertThat(LowestSetBit.clearLowestSetBit(value)).isEqualTo(value & (value - 1));
        }
    }
}

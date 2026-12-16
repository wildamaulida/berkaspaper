package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class ReverseBitsTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, -1, -2, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkReverse(int value) {
        assertThat(ReverseBits.reverseBits(value)).isEqualTo(Integer.reverse(value));
    }

    @Test
    void exhaustivelyChecksSmallSignedDomain() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            assertThat(ReverseBits.reverseBits(value)).isEqualTo(Integer.reverse(value));
        }
    }
}

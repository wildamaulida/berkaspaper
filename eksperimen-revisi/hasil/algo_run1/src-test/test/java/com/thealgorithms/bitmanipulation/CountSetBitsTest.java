package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class CountSetBitsTest {
    @Test
    void countsSetBitsThroughTheInclusiveUpperBound() {
        assertThat(CountSetBits.countSetBits(0)).isZero();
        assertThat(CountSetBits.countSetBits(1)).isEqualTo(1);
        assertThat(CountSetBits.countSetBits(7)).isEqualTo(12);
        assertThat(CountSetBits.countSetBits(7)).isEqualTo(CountSetBits.countSetBitsNaive(7));
        assertThat(CountSetBits.countSetBitsNaive(0)).isZero();
    }

    @Test
    void rejectsNegativeLimitsInBothImplementations() {
        assertThatIllegalArgumentException().isThrownBy(() -> CountSetBits.countSetBits(-1));
        assertThatIllegalArgumentException().isThrownBy(() -> CountSetBits.countSetBitsNaive(-1));
    }
}

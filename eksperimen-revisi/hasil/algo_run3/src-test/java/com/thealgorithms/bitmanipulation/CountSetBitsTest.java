package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CountSetBitsTest {
    @Test
    void countsSetBitsFromOneThroughTheInclusiveLimit() {
        assertThat(CountSetBits.countSetBits(0)).isZero();
        assertThat(CountSetBits.countSetBitsNaive(0)).isZero();
        assertThat(CountSetBits.countSetBits(7)).isEqualTo(12);
        assertThat(CountSetBits.countSetBitsNaive(7)).isEqualTo(12);
        assertThat(CountSetBits.countSetBits(8)).isEqualTo(13);
    }

    @Test
    void rejectsNegativeLimits() {
        assertThatThrownBy(() -> CountSetBits.countSetBits(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountSetBits.countSetBitsNaive(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}

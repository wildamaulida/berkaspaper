package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountBitsFlipTest {
    @Test
    void countsDifferentBitsUsingBothImplementations() {
        assertThat(CountBitsFlip.countBitsFlip(10, 20)).isEqualTo(4L);
        assertThat(CountBitsFlip.countBitsFlipAlternative(10, 20)).isEqualTo(4L);
        assertThat(CountBitsFlip.countBitsFlip(7, 7)).isZero();
        assertThat(CountBitsFlip.countBitsFlipAlternative(7, 7)).isZero();
    }

    @Test
    void countsBitsAcrossTheFullLongWidth() {
        assertThat(CountBitsFlip.countBitsFlip(Long.MIN_VALUE, Long.MAX_VALUE)).isEqualTo(64L);
        assertThat(CountBitsFlip.countBitsFlipAlternative(-1, 0)).isEqualTo(64L);
    }
}

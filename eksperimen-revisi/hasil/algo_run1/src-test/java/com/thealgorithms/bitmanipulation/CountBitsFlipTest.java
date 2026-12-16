package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountBitsFlipTest {
    @Test
    void bothImplementationsCountChangedBitsAcrossLongBoundaries() {
        assertThat(CountBitsFlip.countBitsFlip(10, 20)).isEqualTo(4);
        assertThat(CountBitsFlip.countBitsFlip(7, 7)).isZero();
        assertThat(CountBitsFlip.countBitsFlip(Long.MIN_VALUE, Long.MAX_VALUE)).isEqualTo(64);
        assertThat(CountBitsFlip.countBitsFlipAlternative(10, 20)).isEqualTo(4);
        assertThat(CountBitsFlip.countBitsFlipAlternative(7, 7)).isZero();
        assertThat(CountBitsFlip.countBitsFlipAlternative(Long.MIN_VALUE, Long.MAX_VALUE)).isEqualTo(64);
    }
}

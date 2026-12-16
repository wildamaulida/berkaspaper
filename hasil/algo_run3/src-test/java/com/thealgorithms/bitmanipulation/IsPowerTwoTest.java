package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IsPowerTwoTest {
    @Test
    void acceptsPositivePowersOfTwoAndRejectsOtherValues() {
        assertThat(IsPowerTwo.isPowerTwo(1)).isTrue();
        assertThat(IsPowerTwo.isPowerTwo(1 << 30)).isTrue();
        assertThat(IsPowerTwo.isPowerTwo(0)).isFalse();
        assertThat(IsPowerTwo.isPowerTwo(-8)).isFalse();
        assertThat(IsPowerTwo.isPowerTwo(12)).isFalse();
    }
}

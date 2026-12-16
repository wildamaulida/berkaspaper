package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PowerSumTests {
    private final PowerSum powerSum = new PowerSum();

    @Test
    void countsDistinctNaturalNumberPowerSums() {
        assertThat(powerSum.powSum(10, 2)).isEqualTo(1);
        assertThat(powerSum.powSum(100, 2)).isEqualTo(3);
        assertThat(powerSum.powSum(100, 3)).isEqualTo(1);
    }

    @Test
    void returnsZeroWhenNoPositivePowerSumExistsAndHonorsZeroConvention() {
        assertThat(powerSum.powSum(2, 2)).isZero();
        assertThat(powerSum.powSum(0, 2)).isZero();
        assertThat(powerSum.powSum(0, 0)).isEqualTo(1);
    }
}

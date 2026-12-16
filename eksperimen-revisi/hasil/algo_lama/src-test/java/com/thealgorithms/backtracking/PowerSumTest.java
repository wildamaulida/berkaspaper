package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class PowerSumTest {
    private final PowerSum powerSum = new PowerSum();

    @Test
    @Timeout(2)
    void returnsKnownCountsOfDistinctPowers() {
        assertThat(powerSum.powSum(100, 2)).isEqualTo(3);
        assertThat(powerSum.powSum(100, 3)).isEqualTo(1);
        assertThat(powerSum.powSum(10, 2)).isEqualTo(1);
        assertThat(powerSum.powSum(5, 2)).isEqualTo(1);
    }

    @Test
    @Timeout(2)
    void handlesEmptySumAndZeroTargetConvention() {
        assertThat(powerSum.powSum(0, 0)).isEqualTo(1);
        assertThat(powerSum.powSum(0, 2)).isZero();
        assertThat(powerSum.powSum(1, 1)).isEqualTo(1);
    }
}

package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PowerSumTest {
    private final PowerSum powerSum = new PowerSum();

    @Test
    void countsDistinctPowerRepresentations() {
        assertThat(powerSum.powSum(10, 2)).isEqualTo(1);
        assertThat(powerSum.powSum(100, 3)).isEqualTo(1);
        assertThat(powerSum.powSum(50, 2)).isEqualTo(3);
    }

    @Test
    void handlesZeroAndSumsTooSmallToRepresent() {
        assertThat(powerSum.powSum(0, 0)).isEqualTo(1);
        assertThat(powerSum.powSum(0, 2)).isZero();
        assertThat(powerSum.powSum(1, 3)).isEqualTo(1);
    }
}

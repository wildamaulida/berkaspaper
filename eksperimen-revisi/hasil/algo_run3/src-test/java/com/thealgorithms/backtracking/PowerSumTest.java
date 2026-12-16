package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PowerSumTest {
    private final PowerSum powerSum = new PowerSum();

    @Test
    void countsDistinctPowerRepresentations() {
        assertThat(powerSum.powSum(10, 2)).isEqualTo(1);
        assertThat(powerSum.powSum(100, 2)).isEqualTo(3);
        assertThat(powerSum.powSum(100, 3)).isEqualTo(1);
        assertThat(powerSum.powSum(2, 2)).isZero();
    }

    @Test
    void handlesZeroPowerSpecialCaseAndNegativeTarget() {
        assertThat(powerSum.powSum(0, 0)).isEqualTo(1);
        assertThat(powerSum.powSum(-1, 2)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void countsTheEmptyRepresentationOfZeroForPositivePower() {
        assertThat(powerSum.powSum(0, 2)).isEqualTo(1);
    }
}

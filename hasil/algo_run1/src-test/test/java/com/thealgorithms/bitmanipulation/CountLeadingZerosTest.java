package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountLeadingZerosTest {
    @Test
    void countsLeadingZerosInTheFullThirtyTwoBitRepresentation() {
        assertThat(CountLeadingZeros.countLeadingZeros(0)).isEqualTo(32);
        assertThat(CountLeadingZeros.countLeadingZeros(1)).isEqualTo(31);
        assertThat(CountLeadingZeros.countLeadingZeros(5)).isEqualTo(29);
        assertThat(CountLeadingZeros.countLeadingZeros(-1)).isZero();
        assertThat(CountLeadingZeros.countLeadingZeros(Integer.MIN_VALUE)).isZero();
    }
}

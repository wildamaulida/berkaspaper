package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HammingDistanceTest {
    @Test
    void countsDifferentBitsIncludingSignedIntBits() {
        assertThat(HammingDistance.hammingDistance(1, 4)).isEqualTo(2);
        assertThat(HammingDistance.hammingDistance(0, 0)).isZero();
        assertThat(HammingDistance.hammingDistance(Integer.MIN_VALUE, 0)).isEqualTo(1);
        assertThat(HammingDistance.hammingDistance(-1, 0)).isEqualTo(32);
    }
}

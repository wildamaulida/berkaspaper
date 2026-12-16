package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class HammingDistanceTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, -1, -2, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkXorBitCount(int first) {
        int second = Integer.rotateRight(first, 11) ^ 0xA5A5A5A5;
        assertThat(HammingDistance.hammingDistance(first, second)).isEqualTo(Integer.bitCount(first ^ second));
    }

    @Test
    void exhaustivelyChecksSmallValuesAgainstSeveralPartners() {
        for (int first = 0; first <= 4095; first++) {
            for (int second : new int[] {0, 1, first, first ^ 0xFFFF, -first, Integer.MIN_VALUE}) {
                assertThat(HammingDistance.hammingDistance(first, second)).isEqualTo(Integer.bitCount(first ^ second));
            }
        }
    }
}

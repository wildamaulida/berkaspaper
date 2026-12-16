package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class NumbersDifferentSignsTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, -1, 2, -2, 4095, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesSignBitXor(int first) {
        int second = Integer.rotateRight(first, 5) ^ Integer.MIN_VALUE;
        assertThat(NumbersDifferentSigns.differentSigns(first, second))
            .isEqualTo(((first ^ second) < 0));
    }

    @Test
    void checksSmallSignedDomainAgainstJdkSignComparison() {
        for (int first : BitManipulationTestSupport.smallIntDomain()) {
            for (int second : new int[] {0, 1, -1, -first, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
                assertThat(NumbersDifferentSigns.differentSigns(first, second))
                    .isEqualTo((first < 0) != (second < 0));
            }
        }
    }
}

package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class NonRepeatingNumberFinderTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void xorCancelsPairsAndReturnsTheUniqueElement(int unique) {
        int[] values = {17, unique, -17, 17, -17};
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(values)).isEqualTo(unique);
    }

    @Test
    void coversEverySmallUniqueValueAndEmptyInput() {
        assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[0])).isZero();
        for (int unique = 0; unique <= 4095; unique++) {
            assertThat(NonRepeatingNumberFinder.findNonRepeatingNumber(new int[] {unique, -1, 4, -1, 4}))
                .isEqualTo(unique);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThatThrownBy(() -> NonRepeatingNumberFinder.findNonRepeatingNumber(null))
            .isInstanceOf(NullPointerException.class);
    }
}

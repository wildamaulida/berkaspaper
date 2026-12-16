package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class BinaryPalindromeCheckTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3, 5, 9, 15, 4095, Integer.MAX_VALUE})
    void matchesBinaryStringPalindromeOracle(int value) {
        String binary = Integer.toBinaryString(value);
        String reversed = new StringBuilder(binary).reverse().toString();
        assertThat(BinaryPalindromeCheck.isBinaryPalindrome(value)).isEqualTo(binary.equals(reversed));
    }

    @Test
    void checksEverySmallNonNegativeInteger() {
        for (int value = 0; value <= 4095; value++) {
            String binary = Integer.toBinaryString(value);
            assertThat(BinaryPalindromeCheck.isBinaryPalindrome(value))
                .isEqualTo(binary.contentEquals(new StringBuilder(binary).reverse()));
        }
    }

    @Test
    @Tag("suspected-bug")
    void negativeInputsShouldUseTheirFullTwosComplementBinaryRepresentation() {
        for (int value : new int[] {-1, -2, Integer.MIN_VALUE}) {
            String binary = Integer.toBinaryString(value);
            assertThat(BinaryPalindromeCheck.isBinaryPalindrome(value))
                .isEqualTo(binary.contentEquals(new StringBuilder(binary).reverse()));
        }
    }
}

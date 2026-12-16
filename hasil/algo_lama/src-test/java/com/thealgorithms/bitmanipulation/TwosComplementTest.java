package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class TwosComplementTest {
    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "10", "1010", "0000", "1111", "1000000000000000"})
    void matchesFixedWidthBigIntegerComplement(String binary) {
        assertThat(TwosComplement.twosComplement(binary)).isEqualTo(expectedComplement(binary));
    }

    @Test
    void exhaustivelyChecksEveryBinaryValueThrough4095() {
        for (int value = 0; value <= 4095; value++) {
            String binary = Integer.toBinaryString(value);
            assertThat(TwosComplement.twosComplement(binary)).isEqualTo(expectedComplement(binary));
        }
    }

    @Test
    void rejectsEmptyAndNonBinaryStringsAndNullFailsAtValidation() {
        for (String invalid : new String[] {"", "2", "10a1", " 0"}) {
            assertThatThrownBy(() -> TwosComplement.twosComplement(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input must contain only '0' and '1'.");
        }
        assertThatThrownBy(() -> TwosComplement.twosComplement(null)).isInstanceOf(NullPointerException.class);
    }

    private static String expectedComplement(String binary) {
        BigInteger modulus = BigInteger.ONE.shiftLeft(binary.length());
        BigInteger result = modulus.subtract(new BigInteger(binary, 2));
        String encoded = result.toString(2);
        int width = Math.max(binary.length(), encoded.length());
        return "0".repeat(width - encoded.length()) + encoded;
    }
}

package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class OnesComplementTest {
    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "1010", "0000", "1111", "1000000000000000"})
    void flipsEachBinaryDigit(String binary) {
        StringBuilder expected = new StringBuilder(binary.length());
        for (char bit : binary.toCharArray()) {
            expected.append(bit == '0' ? '1' : '0');
        }
        assertThat(OnesComplement.onesComplement(binary)).isEqualTo(expected.toString());
    }

    @Test
    void exhaustivelyComplementsBinaryRepresentationsThrough4095() {
        for (int value = 0; value <= 4095; value++) {
            String binary = Integer.toBinaryString(value);
            StringBuilder expected = new StringBuilder(binary.length());
            for (char bit : binary.toCharArray()) {
                expected.append(bit == '0' ? '1' : '0');
            }
            assertThat(OnesComplement.onesComplement(binary)).isEqualTo(expected.toString());
        }
    }

    @Test
    void rejectsNullEmptyAndNonBinaryInputsWithExactMessages() {
        for (String invalid : new String[] {null, ""}) {
            assertThatThrownBy(() -> OnesComplement.onesComplement(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input must be a non-empty binary string.");
        }
        for (String invalid : new String[] {"2", "10a1", " 01"}) {
            char badChar = invalid.contains("a") ? 'a' : invalid.contains(" ") ? ' ' : '2';
            assertThatThrownBy(() -> OnesComplement.onesComplement(invalid))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input must contain only '0' and '1'. Found: " + badChar);
        }
    }
}

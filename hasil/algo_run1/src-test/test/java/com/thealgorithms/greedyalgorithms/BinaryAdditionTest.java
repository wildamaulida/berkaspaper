package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BinaryAdditionTest {
    private final BinaryAddition addition = new BinaryAddition();

    @Test
    void computesEverySingleBitSumAndCarry() {
        char[] bits = {'0', '1'};
        for (char first : bits) {
            for (char second : bits) {
                for (char carry : bits) {
                    int count = (first - '0') + (second - '0') + (carry - '0');
                    assertThat(addition.sum(first, second, carry)).isEqualTo((count % 2 == 0) ? '0' : '1');
                    assertThat(addition.carry(first, second, carry)).isEqualTo((count >= 2) ? '1' : '0');
                }
            }
        }
    }

    @Test
    void addsUnequalLengthsAndPropagatesFinalCarry() {
        assertThat(addition.addBinary("1011", "110")).isEqualTo("10001");
        assertThat(addition.addBinary("1", "1")).isEqualTo("10");
        assertThat(addition.addBinary("001", "010")).isEqualTo("011");
    }

    @Test
    void addsEmptyStringsAndZeroes() {
        assertThat(addition.addBinary("", "")).isEmpty();
        assertThat(addition.addBinary("0", "0")).isEqualTo("0");
    }
}

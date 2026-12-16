package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BinaryAdditionTest {

    private final BinaryAddition binaryAddition = new BinaryAddition();

    @Test
    void computesEverySingleBitSumAndCarry() {
        for (char a : new char[] {'0', '1'}) {
            for (char b : new char[] {'0', '1'}) {
                for (char carry : new char[] {'0', '1'}) {
                    int count = (a - '0') + (b - '0') + (carry - '0');
                    assertThat(binaryAddition.sum(a, b, carry)).isEqualTo((char) ('0' + count % 2));
                    assertThat(binaryAddition.carry(a, b, carry)).isEqualTo((char) ('0' + count / 2));
                }
            }
        }
    }

    @Test
    void addsPaddedStringsAndPropagatesFinalCarry() {
        assertThat(binaryAddition.addBinary("1011", "110")).isEqualTo("10001");
        assertThat(binaryAddition.addBinary("1", "1")).isEqualTo("10");
        assertThat(binaryAddition.addBinary("001", "0")).isEqualTo("001");
    }

    @Test
    void addsEmptyStrings() {
        assertThat(binaryAddition.addBinary("", "")).isEmpty();
    }
}

package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BinaryAdditionTest {
    private final BinaryAddition addition = new BinaryAddition();

    @Test
    void addsPaddedBinaryInputsAndChecksSingleBitTruthTables() {
        assertThat(addition.addBinary("1010", "1011")).isEqualTo("10101");
        assertThat(addition.addBinary("1", "111")).isEqualTo("1000");
        assertThat(addition.addBinary("000", "0")).isEqualTo("000");
        assertThat(addition.sum('1', '1', '1')).isEqualTo('1');
        assertThat(addition.carry('1', '0', '1')).isEqualTo('1');
        assertThat(addition.carry('1', '0', '0')).isEqualTo('0');
    }

    @Test
    void matchesBigIntegerForSeededBinaryStringsWithoutMutatingThem() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            String first = new BigInteger(1 + random.nextInt(80), random).toString(2);
            String second = new BigInteger(1 + random.nextInt(80), random).toString(2);
            String expected = new BigInteger(first, 2).add(new BigInteger(second, 2)).toString(2);
            String paddedFirst = first;
            String paddedSecond = second;
            assertThat(addition.addBinary(first, second)).isEqualTo(expected);
            assertThat(first).isEqualTo(paddedFirst);
            assertThat(second).isEqualTo(paddedSecond);
        }
    }

    @Test
    void nullInputThrowsExactNullPointerException() {
        assertThatThrownBy(() -> addition.addBinary(null, "1")).isInstanceOf(NullPointerException.class);
    }
}

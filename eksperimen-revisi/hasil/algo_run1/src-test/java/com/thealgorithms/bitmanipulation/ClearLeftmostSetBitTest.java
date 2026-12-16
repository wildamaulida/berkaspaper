package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ClearLeftmostSetBitTest {
    @Test
    void clearsTheMostSignificantOneBitAndPreservesOtherBits() {
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(26)).isEqualTo(10);
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(1)).isZero();
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(0)).isZero();
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(0b10101)).isEqualTo(0b00101);
    }
}

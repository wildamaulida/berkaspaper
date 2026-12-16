package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ClearLeftmostSetBitTest {
    @Test
    void clearsTheMostSignificantSetBit() {
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(26)).isEqualTo(10);
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(7)).isEqualTo(3);
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(1)).isZero();
    }

    @Test
    void preservesZero() {
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(0)).isZero();
    }

    @Test
    void clearsTheSignBitOfNegativeNumbers() {
        assertThat(ClearLeftmostSetBit.clearLeftmostSetBit(-1)).isEqualTo(Integer.MAX_VALUE);
    }
}

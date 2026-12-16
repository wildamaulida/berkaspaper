package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LowestSetBitTest {
    @Test
    void isolatesTheLowestSetBit() {
        assertThat(LowestSetBit.isolateLowestSetBit(18)).isEqualTo(2);
        assertThat(LowestSetBit.isolateLowestSetBit(0)).isZero();
        assertThat(LowestSetBit.isolateLowestSetBit(-1)).isEqualTo(1);
        assertThat(LowestSetBit.isolateLowestSetBit(Integer.MIN_VALUE)).isEqualTo(Integer.MIN_VALUE);
    }

    @Test
    void clearsTheLowestSetBit() {
        assertThat(LowestSetBit.clearLowestSetBit(18)).isEqualTo(16);
        assertThat(LowestSetBit.clearLowestSetBit(0)).isZero();
        assertThat(LowestSetBit.clearLowestSetBit(-1)).isEqualTo(-2);
        assertThat(LowestSetBit.clearLowestSetBit(Integer.MIN_VALUE)).isZero();
    }
}

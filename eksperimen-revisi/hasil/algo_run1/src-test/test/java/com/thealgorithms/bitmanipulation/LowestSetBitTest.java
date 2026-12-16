package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LowestSetBitTest {
    @Test
    void isolatesAndClearsTheLowestSetBit() {
        assertThat(LowestSetBit.isolateLowestSetBit(18)).isEqualTo(2);
        assertThat(LowestSetBit.clearLowestSetBit(18)).isEqualTo(16);
        assertThat(LowestSetBit.isolateLowestSetBit(0)).isZero();
        assertThat(LowestSetBit.clearLowestSetBit(0)).isZero();
        assertThat(LowestSetBit.isolateLowestSetBit(-8)).isEqualTo(8);
        assertThat(LowestSetBit.clearLowestSetBit(-8)).isEqualTo(-16);
    }
}

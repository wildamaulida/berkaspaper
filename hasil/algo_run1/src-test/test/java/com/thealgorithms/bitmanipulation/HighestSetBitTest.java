package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class HighestSetBitTest {
    @Test
    void returnsZeroBasedHighestSetPositionOrEmptyForZero() {
        assertThat(HighestSetBit.findHighestSetBit(0)).isEmpty();
        assertThat(HighestSetBit.findHighestSetBit(1)).contains(0);
        assertThat(HighestSetBit.findHighestSetBit(18)).contains(4);
        assertThat(HighestSetBit.findHighestSetBit(Integer.MAX_VALUE)).contains(30);
    }

    @Test
    void rejectsNegativeNumbers() {
        assertThatIllegalArgumentException().isThrownBy(() -> HighestSetBit.findHighestSetBit(-1));
    }
}

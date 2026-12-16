package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Optional;
import org.junit.jupiter.api.Test;

class HighestSetBitTest {
    @Test
    void returnsTheZeroBasedIndexOrEmptyForZero() {
        assertThat(HighestSetBit.findHighestSetBit(0)).isEmpty();
        assertThat(HighestSetBit.findHighestSetBit(1)).isEqualTo(Optional.of(0));
        assertThat(HighestSetBit.findHighestSetBit(18)).isEqualTo(Optional.of(4));
        assertThat(HighestSetBit.findHighestSetBit(Integer.MAX_VALUE)).isEqualTo(Optional.of(30));
    }

    @Test
    void rejectsNegativeInputs() {
        assertThatThrownBy(() -> HighestSetBit.findHighestSetBit(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}

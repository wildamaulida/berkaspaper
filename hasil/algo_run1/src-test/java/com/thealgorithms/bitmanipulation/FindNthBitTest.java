package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class FindNthBitTest {
    @Test
    void returnsOneBasedBitPositions() {
        assertThat(FindNthBit.findNthBit(5, 1)).isEqualTo(1);
        assertThat(FindNthBit.findNthBit(5, 2)).isZero();
        assertThat(FindNthBit.findNthBit(5, 3)).isEqualTo(1);
        assertThat(FindNthBit.findNthBit(0, 32)).isZero();
    }

    @Test
    void rejectsPositionsBelowOne() {
        assertThatIllegalArgumentException().isThrownBy(() -> FindNthBit.findNthBit(5, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> FindNthBit.findNthBit(5, -1));
    }

    @Test
    @Tag("suspected-bug")
    void signBitIsReturnedAsOneForNegativeNumbers() {
        assertThat(FindNthBit.findNthBit(Integer.MIN_VALUE, 32))
            .as("bit values must be 0 or 1")
            .isEqualTo(1);
    }
}

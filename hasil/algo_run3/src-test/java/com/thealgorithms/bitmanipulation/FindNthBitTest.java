package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class FindNthBitTest {
    @Test
    void findsOneBasedBitPositions() {
        assertThat(FindNthBit.findNthBit(5, 1)).isEqualTo(1);
        assertThat(FindNthBit.findNthBit(5, 2)).isZero();
        assertThat(FindNthBit.findNthBit(5, 3)).isEqualTo(1);
    }

    @Test
    void rejectsPositionsBelowOne() {
        assertThatThrownBy(() -> FindNthBit.findNthBit(5, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> FindNthBit.findNthBit(5, -1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Tag("suspected-bug")
    void reportsTheSignBitAsZeroOrOneForNegativeIntegers() {
        assertThat(FindNthBit.findNthBit(-1, 32)).isEqualTo(1);
    }
}

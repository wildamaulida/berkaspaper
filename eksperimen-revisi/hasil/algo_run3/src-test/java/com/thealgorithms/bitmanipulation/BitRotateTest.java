package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BitRotateTest {
    @Test
    void rotatesBitsAcrossBothEnds() {
        assertThat(BitRotate.rotateLeft(0x80000001, 1)).isEqualTo(3);
        assertThat(BitRotate.rotateRight(3, 1)).isEqualTo(0x80000001);
        assertThat(BitRotate.rotateLeft(1, 31)).isEqualTo(0x80000000);
        assertThat(BitRotate.rotateRight(0x80000000, 31)).isEqualTo(1);
    }

    @Test
    void normalizesFullTurnsAndPreservesZeroShift() {
        assertThat(BitRotate.rotateLeft(0x81234567, 0)).isEqualTo(0x81234567);
        assertThat(BitRotate.rotateRight(0x81234567, 32)).isEqualTo(0x81234567);
        assertThat(BitRotate.rotateLeft(0x81234567, 64)).isEqualTo(0x81234567);
    }

    @Test
    void rejectsNegativeShifts() {
        assertThatThrownBy(() -> BitRotate.rotateLeft(1, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> BitRotate.rotateRight(1, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}

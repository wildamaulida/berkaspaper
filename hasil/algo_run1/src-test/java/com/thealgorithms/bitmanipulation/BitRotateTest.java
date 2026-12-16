package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BitRotateTest {
    @Test
    void rotatesInBothDirectionsAndNormalizesFullWordShifts() {
        assertThat(BitRotate.rotateLeft(0x80000001, 1)).isEqualTo(3);
        assertThat(BitRotate.rotateRight(3, 1)).isEqualTo(0x80000001);
        assertThat(BitRotate.rotateLeft(0x12345678, 0)).isEqualTo(0x12345678);
        assertThat(BitRotate.rotateRight(-1, 32)).isEqualTo(-1);
        assertThat(BitRotate.rotateLeft(0x12345678, 33)).isEqualTo(0x2468ACF0);
    }

    @Test
    void rejectsNegativeShifts() {
        assertThatIllegalArgumentException().isThrownBy(() -> BitRotate.rotateLeft(1, -1));
        assertThatIllegalArgumentException().isThrownBy(() -> BitRotate.rotateRight(1, -1));
    }
}

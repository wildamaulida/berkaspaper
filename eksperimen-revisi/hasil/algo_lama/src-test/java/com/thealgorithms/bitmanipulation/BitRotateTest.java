package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.InvocationTargetException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class BitRotateTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 31, 32, 33, 63, 64, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void rotationsMatchJdkForEveryShift(int value) {
        for (int shift = 0; shift <= 96; shift++) {
            assertThat(BitRotate.rotateLeft(value, shift)).isEqualTo(Integer.rotateLeft(value, shift));
            assertThat(BitRotate.rotateRight(value, shift)).isEqualTo(Integer.rotateRight(value, shift));
        }
    }

    @Test
    void rotationsCoverFullSmallDomainAndNormalizeLargeShifts() {
        for (int value = 0; value <= 4095; value++) {
            for (int shift : new int[] {0, 1, 7, 31, 32, 33, 63, 127, Integer.MAX_VALUE}) {
                assertThat(BitRotate.rotateLeft(value, shift)).isEqualTo(Integer.rotateLeft(value, shift));
                assertThat(BitRotate.rotateRight(value, shift)).isEqualTo(Integer.rotateRight(value, shift));
            }
        }
    }

    @Test
    void negativeShiftsAreRejectedExactly() {
        assertThatThrownBy(() -> BitRotate.rotateLeft(1, -1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Shift amount cannot be negative: -1");
        assertThatThrownBy(() -> BitRotate.rotateRight(1, -1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Shift amount cannot be negative: -1");
    }

    @Test
    void utilityConstructorRejectsInstantiation() {
        assertThatThrownBy(() -> {
            var constructor = BitRotate.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        }).isInstanceOf(InvocationTargetException.class)
            .hasRootCauseInstanceOf(UnsupportedOperationException.class)
            .hasRootCauseMessage("This is a utility class and cannot be instantiated");
    }
}

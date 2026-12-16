package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.InvocationTargetException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class FindNthBitTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 5, 15, 255, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void matchesJdkBitExtractionForNonSignBitPositions(int value) {
        for (int position = 1; position < Integer.SIZE; position++) {
            assertThat(FindNthBit.findNthBit(value, position)).isEqualTo((value >>> (position - 1)) & 1);
        }
    }

    @Test
    void exhaustivelyChecksSmallValuesAndPositions() {
        for (int value = 0; value <= 4095; value++) {
            for (int position = 1; position < Integer.SIZE; position++) {
                assertThat(FindNthBit.findNthBit(value, position)).isEqualTo((value >>> (position - 1)) & 1);
            }
        }
    }

    @Test
    @Tag("suspected-bug")
    void signBitPositionShouldReturnBitValueOne() {
        assertThat(FindNthBit.findNthBit(Integer.MIN_VALUE, Integer.SIZE)).isEqualTo(1);
    }

    @Test
    void rejectsNonPositiveBitPositionsExactly() {
        for (int position : new int[] {0, -1, Integer.MIN_VALUE}) {
            assertThatThrownBy(() -> FindNthBit.findNthBit(1, position))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Bit position must be greater than or equal to 1.");
        }
    }

    @Test
    void utilityConstructorRejectsInstantiation() {
        assertThatThrownBy(() -> {
            var constructor = FindNthBit.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        }).isInstanceOf(InvocationTargetException.class)
            .hasRootCauseInstanceOf(UnsupportedOperationException.class)
            .hasRootCauseMessage("Utility class");
    }
}

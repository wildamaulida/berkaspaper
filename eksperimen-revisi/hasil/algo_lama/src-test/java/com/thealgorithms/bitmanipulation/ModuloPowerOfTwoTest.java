package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class ModuloPowerOfTwoTest {
    @Test
    void matchesFloorModuloAgainstJdkAcrossSmallSignedDomain() {
        for (int value : BitManipulationTestSupport.smallIntDomain()) {
            for (int exponent = 1; exponent <= 12; exponent++) {
                int divisor = 1 << exponent;
                assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(value, exponent))
                    .isEqualTo(Math.floorMod(value, divisor));
            }
        }
    }

    @Test
    void rejectsNonPositiveExponentExactly() {
        for (int exponent : new int[] {0, -1, Integer.MIN_VALUE}) {
            assertThatThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(7, exponent))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("The exponent must be positive");
        }
    }

    @Test
    @Tag("suspected-bug")
    void exponentsAtLeastTheIntWidthShouldPreserveNonNegativeDividend() {
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(4095, Integer.SIZE)).isEqualTo(4095);
    }
}

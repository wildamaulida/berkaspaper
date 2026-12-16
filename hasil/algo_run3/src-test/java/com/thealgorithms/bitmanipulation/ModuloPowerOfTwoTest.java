package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class ModuloPowerOfTwoTest {
    @Test
    void computesRemaindersUsingTheLowBits() {
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(29, 3)).isEqualTo(5);
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(16, 4)).isZero();
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(13, 1)).isEqualTo(1);
    }

    @Test
    void requiresAPositiveExponent() {
        assertThatThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(5, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(5, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}

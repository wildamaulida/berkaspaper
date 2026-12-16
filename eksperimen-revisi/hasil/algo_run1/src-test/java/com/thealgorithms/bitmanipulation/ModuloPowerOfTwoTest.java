package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class ModuloPowerOfTwoTest {
    @Test
    void computesRemaindersForPositiveAndNegativeValues() {
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(19, 3)).isEqualTo(3);
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(16, 3)).isZero();
        assertThat(ModuloPowerOfTwo.moduloPowerOfTwo(-1, 3)).isEqualTo(7);
    }

    @Test
    void requiresPositiveExponent() {
        assertThatIllegalArgumentException().isThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(5, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> ModuloPowerOfTwo.moduloPowerOfTwo(5, -1));
    }
}

package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DecimalToAnyUsingStackTest {
    @Test
    void convertsZeroAndValuesAtRadixBoundaries() {
        assertThat(DecimalToAnyUsingStack.convert(0, 2)).isEqualTo("0");
        assertThat(DecimalToAnyUsingStack.convert(255, 16)).isEqualTo("FF");
        assertThat(DecimalToAnyUsingStack.convert(31, 2)).isEqualTo("11111");
        assertThat(DecimalToAnyUsingStack.convert(35, 16)).isEqualTo("23");
    }

    @Test
    void rejectsNegativeNumbersAndRadicesOutsideSupportedRange() {
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(-1, 10));
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(5, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(5, 17));
    }
}

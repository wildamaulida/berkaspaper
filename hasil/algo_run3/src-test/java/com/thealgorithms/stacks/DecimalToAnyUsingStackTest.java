package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DecimalToAnyUsingStackTest {
    @Test
    void convertsZeroAndDigitsAcrossSupportedBases() {
        assertThat(DecimalToAnyUsingStack.convert(0, 2)).isEqualTo("0");
        assertThat(DecimalToAnyUsingStack.convert(10, 2)).isEqualTo("1010");
        assertThat(DecimalToAnyUsingStack.convert(255, 16)).isEqualTo("FF");
        assertThat(DecimalToAnyUsingStack.convert(31, 16)).isEqualTo("1F");
        assertThat(DecimalToAnyUsingStack.convert(15, 15)).isEqualTo("10");
    }

    @Test
    void rejectsNegativeNumbersAndUnsupportedRadices() {
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(-1, 10));
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(1, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(1, 17));
    }
}

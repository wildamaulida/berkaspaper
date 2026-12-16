package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DecimalToAnyUsingStackTest {
    @Test
    void convertsCanonicalAndBoundaryValuesForRadixRange() {
        assertThat(DecimalToAnyUsingStack.convert(0, 2)).isEqualTo("0");
        assertThat(DecimalToAnyUsingStack.convert(255, 16)).isEqualTo("FF");
        assertThat(DecimalToAnyUsingStack.convert(255, 2)).isEqualTo("11111111");
        assertThat(DecimalToAnyUsingStack.convert(Integer.MAX_VALUE, 2)).isEqualTo(Integer.toString(Integer.MAX_VALUE, 2));
        for (int radix = 2; radix <= 16; radix++) {
            assertThat(DecimalToAnyUsingStack.convert(123456, radix)).isEqualTo(Integer.toString(123456, radix).toUpperCase());
        }
    }

    @Test
    void throwsExactExceptionsForNegativeNumberAndInvalidRadices() {
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(-1, 10))
            .withMessage("Number must be non-negative.");
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(1, 1))
            .withMessage("Invalid radix: 1. Radix must be between 2 and 16.");
        assertThatIllegalArgumentException().isThrownBy(() -> DecimalToAnyUsingStack.convert(1, 17))
            .withMessage("Invalid radix: 17. Radix must be between 2 and 16.");
    }
}

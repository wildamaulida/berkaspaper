package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MyAtoiTest {
    @Test
    void parsesSignsWhitespaceAndLeadingDigitsOnly() {
        assertThat(MyAtoi.myAtoi("  -42xyz")).isEqualTo(-42);
        assertThat(MyAtoi.myAtoi("+17")).isEqualTo(17);
        assertThat(MyAtoi.myAtoi("words 12")).isZero();
        assertThat(MyAtoi.myAtoi("")).isZero();
        assertThat(MyAtoi.myAtoi(null)).isZero();
    }

    @Test
    void clampsBothIntegerOverflowBoundaries() {
        assertThat(MyAtoi.myAtoi("2147483648")).isEqualTo(Integer.MAX_VALUE);
        assertThat(MyAtoi.myAtoi("-2147483649")).isEqualTo(Integer.MIN_VALUE);
        assertThat(MyAtoi.myAtoi("-2147483648")).isEqualTo(Integer.MIN_VALUE);
    }
}

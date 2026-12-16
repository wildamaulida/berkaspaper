package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.CsvSource;

class MyAtoiTest {
    @ParameterizedTest
    @NullAndEmptySource
    void nullAndEmptyReturnZero(String input) {
        assertThat(MyAtoi.myAtoi(input)).isZero();
    }

    @ParameterizedTest
    @CsvSource({"'42', 42", "'   -42xyz', -42", "'+17', 17", "'words 4', 0", "'+-2', 0", "'0', 0", "'2147483648', 2147483647", "'-2147483649', -2147483648"})
    void parsesSignsDigitsAndSaturatesAtIntBounds(String input, int expected) {
        assertThat(MyAtoi.myAtoi(input)).isEqualTo(expected);
    }

    @Test
    void acceptsOnlyAsciiDigitsAfterJavaTrim() {
        assertThat(MyAtoi.myAtoi("\t12 ")).isEqualTo(12);
        assertThat(MyAtoi.myAtoi("１２")).isZero();
        assertThat(MyAtoi.myAtoi(" 12")).isZero();
    }
}

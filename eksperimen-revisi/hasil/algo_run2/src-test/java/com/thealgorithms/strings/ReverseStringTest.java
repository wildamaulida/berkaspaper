package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

class ReverseStringTest {

    @ParameterizedTest
    @CsvSource({"'algorithm', 'mhtirogla'", "'a', 'a'", "'', ''"})
    void shouldReverseStringAcrossImplementations(String input, String expected) {
        assertThat(ReverseString.reverse(input)).isEqualTo(expected);
        assertThat(ReverseString.reverse2(input)).isEqualTo(expected);
        assertThat(ReverseString.reverse3(input)).isEqualTo(expected);
        assertThat(ReverseString.reverseStringUsingStack(input)).isEqualTo(expected);
        assertThat(ReverseString.reverseStringUsingRecursion(input)).isEqualTo(expected);
    }

    @Test
    void shouldReturnNullFromNullTolerantImplementation() {
        assertThat(ReverseString.reverse2(null)).isNull();
    }

    @Test
    void shouldRejectNullInStackImplementation() {
        assertThatIllegalArgumentException().isThrownBy(() -> ReverseString.reverseStringUsingStack(null));
    }
}

package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CountCharTest {

    @ParameterizedTest
    @CsvSource({"'hello world', 10", "'  a  b ', 2", "'', 0"})
    void shouldCountOnlyNonWhitespaceCharacters(String input, int expectedCount) {
        assertThat(CountChar.countCharacters(input)).isEqualTo(expectedCount);
    }

    @Test
    void shouldReturnZeroForNullInput() {
        assertThat(CountChar.countCharacters(null)).isZero();
    }
}

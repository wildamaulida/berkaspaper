package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class CountCharTest {
    @ParameterizedTest
    @NullAndEmptySource
    void nullAndEmptyContainNoNonWhitespaceCharacters(String input) {
        assertThat(CountChar.countCharacters(input)).isZero();
    }

    @Test
    void countsNonWhitespaceUtf16CodeUnits() {
        assertThat(CountChar.countCharacters(" a\tb\n")).isEqualTo(2);
        assertThat(CountChar.countCharacters("😀")).isEqualTo(2);
    }
}

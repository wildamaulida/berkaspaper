package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CountCharTest {
    @Test
    void countsCharactersButIgnoresWhitespace() {
        assertThat(CountChar.countCharacters(" a\tb\n")).isEqualTo(2);
        assertThat(CountChar.countCharacters("")).isZero();
        assertThat(CountChar.countCharacters(null)).isZero();
    }
}

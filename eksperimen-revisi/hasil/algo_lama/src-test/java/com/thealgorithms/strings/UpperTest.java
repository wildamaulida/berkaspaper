package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class UpperTest {
    @Test
    void uppercasesAsciiAndUnicodeAndRunsDriver() {
        MainStreamAssertions.assertNoOutput(() -> Upper.main(new String[0]));
        assertThat(Upper.toUpperCase("abc123")).isEqualTo("ABC123");
        assertThat(Upper.toUpperCase("")).isEmpty();
        assertThat(Upper.toUpperCase("äbc 😀")).isEqualTo("ÄBC 😀");
    }

    @Test
    void nullUsesExactIllegalArgumentExceptionContract() {
        assertThatThrownBy(() -> Upper.toUpperCase(null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input string cannot be null");
    }
}

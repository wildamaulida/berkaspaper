package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class LowerTest {
    @Test
    void convertsAsciiAndUnicodeCharactersAndRunsDriver() {
        MainStreamAssertions.assertNoOutput(() -> Lower.main(new String[0]));
        assertThat(Lower.toLowerCase("ABC123")).isEqualTo("abc123");
        assertThat(Lower.toLowerCase("")).isEmpty();
        assertThat(Lower.toLowerCase("ÄBC 😀")).isEqualTo("äbc 😀");
    }

    @Test
    void nullThrowsNaturalNullPointerException() {
        assertThatThrownBy(() -> Lower.toLowerCase(null)).isInstanceOf(NullPointerException.class);
    }
}

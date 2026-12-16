package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class UpperTest {

    @Test
    void uppercasesLettersAndPreservesOtherCharacters() {
        assertThat(Upper.toUpperCase("aBc 123")).isEqualTo("ABC 123");
        assertThat(Upper.toUpperCase("")).isEmpty();
    }

    @Test
    void rejectsNullInput() {
        assertThatThrownBy(() -> Upper.toUpperCase(null)).isInstanceOf(IllegalArgumentException.class);
    }
}

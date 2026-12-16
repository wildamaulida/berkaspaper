package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class UpperTest {
    @Test
    void uppercasesLettersAndPreservesSymbols() {
        assertThat(Upper.toUpperCase("aBc-123")).isEqualTo("ABC-123");
        assertThat(Upper.toUpperCase("")).isEmpty();
    }

    @Test
    void rejectsNull() {
        assertThatIllegalArgumentException().isThrownBy(() -> Upper.toUpperCase(null));
    }
}

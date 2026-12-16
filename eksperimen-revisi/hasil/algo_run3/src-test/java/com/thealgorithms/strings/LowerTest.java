package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LowerTest {

    @Test
    void lowercasesLettersAndPreservesOtherCharacters() {
        assertThat(Lower.toLowerCase("AbC 123")).isEqualTo("abc 123");
        assertThat(Lower.toLowerCase("")).isEmpty();
    }
}

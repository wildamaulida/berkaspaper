package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class LyndonFactorizationTest {
    @Test
    void factorizesIntoNonincreasingLyndonWords() {
        assertThat(LyndonFactorization.factorize("")).isEmpty();
        assertThat(LyndonFactorization.factorize("a")).containsExactly("a");
        assertThat(LyndonFactorization.factorize("ab")).containsExactly("ab");
        assertThat(LyndonFactorization.factorize("baba")).containsExactly("b", "ab", "a");
        assertThat(LyndonFactorization.factorize("caba")).containsExactly("c", "ab", "a");
        assertThat(LyndonFactorization.factorize("😀a")).containsExactly("😀", "a");
    }

    @Test
    void factorsReconstructInputAndNullHasExactException() {
        String input = "banana";
        assertThat(String.join("", LyndonFactorization.factorize(input))).isEqualTo(input);
        assertThatThrownBy(() -> LyndonFactorization.factorize(null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("text must not be null");
    }
}

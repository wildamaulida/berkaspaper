package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class LyndonFactorizationTest {

    @Test
    void factorizesIntoNonincreasingLyndonWords() {
        assertThat(LyndonFactorization.factorize("banana")).containsExactly("b", "an", "an", "a");
        assertThat(LyndonFactorization.factorize("")).isEmpty();
        assertThat(LyndonFactorization.factorize("abc")).isEqualTo(List.of("abc"));
    }

    @Test
    void rejectsNullText() {
        assertThatThrownBy(() -> LyndonFactorization.factorize(null)).isInstanceOf(IllegalArgumentException.class);
    }
}

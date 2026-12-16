package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.Test;

class LyndonFactorizationTest {
    @Test
    void returnsNonIncreasingLyndonFactors() {
        assertThat(LyndonFactorization.factorize("banana")).isEqualTo(List.of("b", "an", "an", "a"));
        assertThat(LyndonFactorization.factorize("")).isEmpty();
        assertThat(LyndonFactorization.factorize("aaaa")).isEqualTo(List.of("a", "a", "a", "a"));
    }

    @Test
    void rejectsNullInput() {
        assertThatIllegalArgumentException().isThrownBy(() -> LyndonFactorization.factorize(null));
    }
}

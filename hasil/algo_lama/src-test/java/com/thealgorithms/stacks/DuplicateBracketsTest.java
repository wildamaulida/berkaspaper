package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DuplicateBracketsTest {
    @Test
    void detectsRedundantPairsButNotNecessaryPairs() {
        assertThat(DuplicateBrackets.check("((a+b))")).isTrue();
        assertThat(DuplicateBrackets.check("(a+b)")).isFalse();
        assertThat(DuplicateBrackets.check("(a+(b*c))")).isFalse();
        assertThat(DuplicateBrackets.check("")).isFalse();
    }

    @Test
    void rejectsNullWithExactMessage() {
        assertThatIllegalArgumentException().isThrownBy(() -> DuplicateBrackets.check(null))
            .withMessage("Input expression cannot be null.");
    }
}

package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class DuplicateBracketsTest {
    @Test
    void distinguishesRedundantBracketsFromExpressionGrouping() {
        assertThat(DuplicateBrackets.check("((a+b))")).isTrue();
        assertThat(DuplicateBrackets.check("(a+b)")).isFalse();
        assertThat(DuplicateBrackets.check("(a+(b*c))")).isFalse();
        assertThat(DuplicateBrackets.check("a+b")).isFalse();
    }

    @Test
    void rejectsNullExpression() {
        assertThatIllegalArgumentException().isThrownBy(() -> DuplicateBrackets.check(null));
    }
}

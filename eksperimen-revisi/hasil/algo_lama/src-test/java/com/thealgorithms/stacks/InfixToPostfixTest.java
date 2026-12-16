package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class InfixToPostfixTest {
    @Test
    void convertsOperandsParenthesesAndOperatorPrecedence() {
        assertThat(InfixToPostfix.infix2PostFix("a+b*c")).isEqualTo("abc*+");
        assertThat(InfixToPostfix.infix2PostFix("(a+b)*c")).isEqualTo("ab+c*");
        assertThat(InfixToPostfix.infix2PostFix("")).isEmpty();
        assertThat(InfixToPostfix.infix2PostFix("a")).isEqualTo("a");
    }

    @Test
    void reportsUnbalancedBracketsAndNullInput() {
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPostfix.infix2PostFix("(a+b"))
            .withMessage("Invalid expression: unbalanced brackets.");
        assertThatThrownBy(() -> InfixToPostfix.infix2PostFix(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @Tag("suspected-bug")
    void exponentiationIsRightAssociative() {
        assertThat(InfixToPostfix.infix2PostFix("a^b^c")).isEqualTo("abc^^");
    }
}

package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class InfixToPrefixTest {
    @Test
    void convertsOperatorsByPrecedenceAndParentheses() {
        assertThat(InfixToPrefix.infix2Prefix("a+b*c")).isEqualTo("+a*bc");
        assertThat(InfixToPrefix.infix2Prefix("(a+b)*c")).isEqualTo("*+abc");
        assertThat(InfixToPrefix.infix2Prefix("  ")).isEmpty();
    }

    @Test
    void rejectsUnbalancedParenthesesAndNullInput() {
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPrefix.infix2Prefix("(a+b"));
        assertThatNullPointerException().isThrownBy(() -> InfixToPrefix.infix2Prefix(null));
    }
}

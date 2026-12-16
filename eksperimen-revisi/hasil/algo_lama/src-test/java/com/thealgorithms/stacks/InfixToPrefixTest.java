package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class InfixToPrefixTest {
    @Test
    void convertsCanonicalExpressionsAndTrimsWhitespace() {
        assertThat(InfixToPrefix.infix2Prefix("a+b*c")).isEqualTo("+a*bc");
        assertThat(InfixToPrefix.infix2Prefix("(a+b)*c")).isEqualTo("*+abc");
        assertThat(InfixToPrefix.infix2Prefix("  ")).isEmpty();
        assertThat(InfixToPrefix.infix2Prefix("  a+b  ")).isEqualTo("+ab");
    }

    @Test
    void validatesBracketsAndNullInputWithExactException() {
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPrefix.infix2Prefix("(a+b"))
            .withMessage("Invalid expression: unbalanced brackets.");
        assertThatThrownBy(() -> InfixToPrefix.infix2Prefix(null)).isInstanceOf(NullPointerException.class)
            .hasMessage("Input expression cannot be null.");
    }

    @Test
    @Tag("suspected-bug")
    void exponentiationIsRightAssociative() {
        assertThat(InfixToPrefix.infix2Prefix("a^b^c")).isEqualTo("^a^bc");
    }
}

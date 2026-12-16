package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;

class InfixToPrefixTest {
    @Test
    void convertsExpressionsAndIgnoresSurroundingWhitespace() {
        assertThat(InfixToPrefix.infix2Prefix("2*(3+4)")).isEqualTo("*2+34");
        assertThat(InfixToPrefix.infix2Prefix("a+b*c")).isEqualTo("+a*bc");
        assertThat(InfixToPrefix.infix2Prefix("  ")).isEmpty();
        assertThat(InfixToPrefix.infix2Prefix(" a ")).isEqualTo("a");
    }

    @Test
    void rejectsNullAndUnbalancedInput() {
        assertThatNullPointerException().isThrownBy(() -> InfixToPrefix.infix2Prefix(null));
        assertThatIllegalArgumentException().isThrownBy(() -> InfixToPrefix.infix2Prefix("(a+b"));
    }
}

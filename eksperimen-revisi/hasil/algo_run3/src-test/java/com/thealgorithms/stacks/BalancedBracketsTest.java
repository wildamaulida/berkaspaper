package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BalancedBracketsTest {
    @Test
    void recognizesAllSupportedBracketPairsAndNesting() {
        assertThat(BalancedBrackets.isPaired('(', ')')).isTrue();
        assertThat(BalancedBrackets.isPaired('[', ']')).isTrue();
        assertThat(BalancedBrackets.isPaired('{', '}')).isTrue();
        assertThat(BalancedBrackets.isPaired('<', '>')).isTrue();
        assertThat(BalancedBrackets.isPaired('(', ']')).isFalse();
        assertThat(BalancedBrackets.isBalanced("()[]{}<>[({})]")).isTrue();
        assertThat(BalancedBrackets.isBalanced("")).isTrue();
    }

    @Test
    void rejectsMismatchesAndNonBracketCharacters() {
        assertThat(BalancedBrackets.isBalanced("([)]")).isFalse();
        assertThat(BalancedBrackets.isBalanced("(()")).isFalse();
        assertThat(BalancedBrackets.isBalanced("a")).isFalse();
        assertThatIllegalArgumentException().isThrownBy(() -> BalancedBrackets.isBalanced(null));
    }
}

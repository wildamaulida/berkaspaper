package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BalancedBracketsTest {
    @Test
    void recognizesPairedAndNestedBrackets() {
        assertThat(BalancedBrackets.isPaired('(', ')')).isTrue();
        assertThat(BalancedBrackets.isPaired('<', '>')).isTrue();
        assertThat(BalancedBrackets.isPaired('(', ']')).isFalse();
        assertThat(BalancedBrackets.isBalanced("()[]{}<>")).isTrue();
        assertThat(BalancedBrackets.isBalanced("{[()<>]}")).isTrue();
        assertThat(BalancedBrackets.isBalanced("")).isTrue();
    }

    @Test
    void rejectsMismatchedUnmatchedAndNonBracketCharacters() {
        assertThat(BalancedBrackets.isBalanced("([)]")).isFalse();
        assertThat(BalancedBrackets.isBalanced("(()")).isFalse();
        assertThat(BalancedBrackets.isBalanced("()x")).isFalse();
        assertThatIllegalArgumentException().isThrownBy(() -> BalancedBrackets.isBalanced(null));
    }
}

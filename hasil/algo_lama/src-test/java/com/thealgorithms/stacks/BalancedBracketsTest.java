package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class BalancedBracketsTest {
    @Test
    void recognizesAllSupportedBracketPairsAndNestedExpressions() {
        assertThat(BalancedBrackets.isPaired('(', ')')).isTrue();
        assertThat(BalancedBrackets.isPaired('[', ']')).isTrue();
        assertThat(BalancedBrackets.isPaired('{', '}')).isTrue();
        assertThat(BalancedBrackets.isPaired('<', '>')).isTrue();
        assertThat(BalancedBrackets.isBalanced("()()[()]{}<>")).isTrue();
        assertThat(BalancedBrackets.isBalanced("")).isTrue();
    }

    @Test
    void rejectsWrongOrderUnmatchedAndNonBracketCharacters() {
        assertThat(BalancedBrackets.isBalanced("[(])")).isFalse();
        assertThat(BalancedBrackets.isBalanced("(()")).isFalse();
        assertThat(BalancedBrackets.isBalanced("a()")).isFalse();
        assertThat(BalancedBrackets.isPaired('(', ']')).isFalse();
    }

    @Test
    void rejectsNullWithDocumentedException() {
        assertThatIllegalArgumentException().isThrownBy(() -> BalancedBrackets.isBalanced(null)).withMessage("brackets is null");
    }
}

package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class WordLadderTest {
    @Test
    void findsShortestLadderOrReturnsZeroWhenTargetIsUnreachable() {
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog")))
            .isEqualTo(5);
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot", "dog"))).isZero();
        assertThat(WordLadder.ladderLength("a", "c", List.of("b", "c"))).isEqualTo(2);
        assertThat(WordLadder.ladderLength("ab", "cd", List.of("cd"))).isZero();
    }

    @Test
    void nullDictionaryUsesNaturalNullPointerException() {
        assertThatThrownBy(() -> WordLadder.ladderLength("a", "b", null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @Tag("suspected-bug")
    void identicalBeginAndEndWordsShouldHaveOneWordLadder() {
        assertThat(WordLadder.ladderLength("same", "same", List.of("same"))).isEqualTo(1);
    }
}

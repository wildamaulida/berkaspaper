package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class WordLadderTest {

    @Test
    void findsShortestTransformationLength() {
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"))).isEqualTo(5);
    }

    @Test
    void returnsZeroWhenEndWordIsUnavailableOrUnreachable() {
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("hot", "dot"))).isZero();
        assertThat(WordLadder.ladderLength("hit", "cog", List.of("cog"))).isZero();
    }
}

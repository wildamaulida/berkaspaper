package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CelebrityFinderTest {
    @Test
    void findsCelebrityAfterVerifyingCandidate() {
        int[][] party = {{0, 1, 0}, {0, 0, 0}, {0, 1, 0}};
        assertThat(CelebrityFinder.findCelebrity(party)).isEqualTo(1);
    }

    @Test
    void returnsMinusOneWhenThereIsNoCelebrityAndHandlesOnePerson() {
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0, 1}, {1, 0}})).isEqualTo(-1);
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0}})).isEqualTo(0);
    }
}

package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CelebrityFinderTest {
    @Test
    void findsCelebrityAndHandlesSinglePersonParty() {
        int[][] party = {{0, 1, 1}, {0, 0, 1}, {0, 0, 0}};
        assertThat(CelebrityFinder.findCelebrity(party)).isEqualTo(2);
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0}})).isZero();
    }

    @Test
    void returnsMinusOneWhenNoPersonIsKnownByEveryoneWithoutKnowingOthers() {
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0, 1}, {1, 0}})).isEqualTo(-1);
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0, 0}, {0, 0}})).isEqualTo(-1);
    }

    @Test
    @Tag("suspected-bug")
    void emptyPartyHasNoCelebrity() {
        assertThat(CelebrityFinder.findCelebrity(new int[0][0])).isEqualTo(-1);
    }
}

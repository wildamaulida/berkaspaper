package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CelebrityFinderTest {
    @Test
    void findsCelebrityAndRejectsPartyWithoutOne() {
        int[][] partyWithCelebrity = {{0, 1, 1}, {0, 0, 0}, {0, 1, 0}};
        int[][] partyWithoutCelebrity = {{0, 1, 0}, {0, 0, 1}, {1, 0, 0}};

        assertThat(CelebrityFinder.findCelebrity(partyWithCelebrity)).isEqualTo(1);
        assertThat(CelebrityFinder.findCelebrity(partyWithoutCelebrity)).isEqualTo(-1);
    }

    @Test
    void handlesSinglePersonParty() {
        assertThat(CelebrityFinder.findCelebrity(new int[][] {{0}})).isZero();
    }
}

package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ShortestCoprimeSegmentBehaviorTest {

    @Test
    void returnsTheShortestCoprimeSegmentAndKeepsTheEarliestTie() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {6, 10, 7, 9}))
            .containsExactly(10, 7);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {4, 6, 3}))
            .containsExactly(4, 6, 3);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {1})).containsExactly(1);
    }

    @Test
    void returnsEmptyForNullEmptyOrArraysWithoutACoprimeSegment() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(null)).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[0])).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {6, 10, 14})).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {2})).isEmpty();
    }

    @Test
    void evaluatesSegmentsContainingZeroAndOne() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {0, 4, 6, 9}))
            .containsExactly(4, 6, 9);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {0, 1})).containsExactly(1);
    }
}

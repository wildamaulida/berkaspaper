package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ShortestCoprimeSegmentTest {
    @Test
    void returnsTheShortestContiguousSegmentWithGcdOne() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {6, 10, 15, 7})).containsExactly(15, 7);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {2, 3})).containsExactly(2, 3);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {1})).containsExactly(1);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {12, 18, 30})).isEmpty();
    }

    @Test
    void returnsAnEmptyArrayForNullOrEmptyInput() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(null)).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[0])).isEmpty();
    }
}

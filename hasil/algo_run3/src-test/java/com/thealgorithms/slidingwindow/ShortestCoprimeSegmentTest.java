package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ShortestCoprimeSegmentTest {

    @Test
    void findsShortestSegmentWithGreatestCommonDivisorOne() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {6, 10, 15})).containsExactly(6L, 10L, 15L);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {7, 1, 9})).containsExactly(1L);
    }

    @Test
    void returnsEmptyForNullEmptyOrNoCoprimeSegment() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(null)).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[0])).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {2, 4, 8})).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {0, 0})).isEmpty();
    }

    @Test
    void handlesBoundaryWindowsAndKeepsEarliestAmongEqualShortestSegments() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {4, 9})).containsExactly(4L, 9L);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {2, 3, 6, 5})).containsExactly(2L, 3L);
    }

    @Test
    @Tag("suspected-bug")
    void negativeValuesShouldNotOverflowGcdCalculation() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {-6, 9})).containsExactly(-6L, 9L);
    }
}

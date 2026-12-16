package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ShortestCoprimeSegmentTest {
    @Test
    void findsShortestCoprimeSegmentAndHandlesNoSolutionAndBoundaries() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {6, 35, 10})).containsExactly(6, 35);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {6, 10, 15})).containsExactly(6, 10, 15);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {2, 4, 8})).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {1})).containsExactly(1);
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {7})).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[0])).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(null)).isEmpty();
    }

    @Test
    void seededPositiveArraysMatchBruteForceAndRemainUnchanged() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            long[] values = new long[random.nextInt(11)];
            for (int i = 0; i < values.length; i++) {
                values[i] = 1 + random.nextInt(50);
            }
            long[] original = values.clone();
            assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(values)).containsExactly(bruteForce(values));
            assertThat(values).containsExactly(original);
        }
    }

    @Test
    @Tag("suspected-bug")
    void negativeInputsShouldUseAbsoluteGcd() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {-2, 3})).containsExactly(-2, 3);
    }

    @Test
    void nullAndEmptyInputsReturnEmptyArrays() {
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(null)).isEmpty();
        assertThat(ShortestCoprimeSegment.shortestCoprimeSegment(new long[] {0, 0, 0, 0})).isEmpty();
    }

    private static long[] bruteForce(long[] values) {
        for (int width = 1; width <= values.length; width++) {
            for (int start = 0; start + width <= values.length; start++) {
                long gcd = 0;
                for (int i = start; i < start + width; i++) {
                    gcd = gcd(gcd, Math.abs(values[i]));
                }
                if (gcd == 1) {
                    return java.util.Arrays.copyOfRange(values, start, start + width);
                }
            }
        }
        return new long[0];
    }

    private static long gcd(long first, long second) {
        return second == 0 ? first : gcd(second, first % second);
    }
}

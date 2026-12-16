package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MaximumSlidingWindowTest {
    private final MaximumSlidingWindow algorithm = new MaximumSlidingWindow();

    @Test
    void computesMaximumForCanonicalSortedNegativeAndFullWidthInputs() {
        assertThat(algorithm.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))
            .containsExactly(3, 3, 5, 5, 6, 7);
        assertThat(algorithm.maxSlidingWindow(new int[] {-8, -2, -5, -2}, 2)).containsExactly(-2, -2, -2);
        assertThat(algorithm.maxSlidingWindow(new int[] {1, 2, 3}, 1)).containsExactly(1, 2, 3);
        assertThat(algorithm.maxSlidingWindow(new int[] {1, 2, 3}, 3)).containsExactly(3);
    }

    @Test
    void seededWindowsMatchBruteForceAndDoNotModifyInput() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = new int[1 + random.nextInt(14)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(41) - 20;
            }
            int width = 1 + random.nextInt(values.length);
            int[] original = values.clone();
            assertThat(algorithm.maxSlidingWindow(values, width)).containsExactly(bruteForce(values, width));
            assertThat(values).containsExactly(original);
        }
    }

    @Test
    void invalidWindowsReturnEmptyResult() {
        int[] values = {2, 1};
        assertThat(algorithm.maxSlidingWindow(null, 1)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(new int[0], 1)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(values, 0)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(values, -1)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(values, 3)).isEmpty();
    }

    private static int[] bruteForce(int[] values, int width) {
        int[] maxima = new int[values.length - width + 1];
        for (int start = 0; start < maxima.length; start++) {
            maxima[start] = values[start];
            for (int i = start + 1; i < start + width; i++) {
                maxima[start] = Math.max(maxima[start], values[i]);
            }
        }
        return maxima;
    }
}

package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MaximumSlidingWindowTest {

    private final MaximumSlidingWindow maximumSlidingWindow = new MaximumSlidingWindow();

    @Test
    void returnsMaximumForEveryWindow() {
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)).containsExactly(3, 3, 5, 5, 6, 7);
    }

    @Test
    void handlesNegativeRepeatedAndIncreasingValues() {
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {-4, -2, -5}, 2)).containsExactly(-2, -2);
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {3, 3, 3}, 2)).containsExactly(3, 3);
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {1, 2, 3}, 1)).containsExactly(1, 2, 3);
    }

    @Test
    void handlesEmptySingleAndFullArrayWindows() {
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[0], 1)).isEmpty();
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {-8}, 1)).containsExactly(-8);
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {2, -1, 5}, 3)).containsExactly(5);
    }

    @Test
    void returnsEmptyForNullOrInvalidWindowSizes() {
        assertThat(maximumSlidingWindow.maxSlidingWindow(null, 1)).isEmpty();
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {1}, 0)).isEmpty();
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {1}, -1)).isEmpty();
        assertThat(maximumSlidingWindow.maxSlidingWindow(new int[] {1}, 2)).isEmpty();
    }
}

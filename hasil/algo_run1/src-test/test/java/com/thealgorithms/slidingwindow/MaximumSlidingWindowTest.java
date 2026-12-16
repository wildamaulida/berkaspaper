package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MaximumSlidingWindowTest {
    @Test
    void returnsTheMaximumForEveryWindow() {
        MaximumSlidingWindow algorithm = new MaximumSlidingWindow();

        assertThat(algorithm.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)).containsExactly(3, 3, 5, 5, 6, 7);
        assertThat(algorithm.maxSlidingWindow(new int[] {-5, -2, -8}, 1)).containsExactly(-5, -2, -8);
        assertThat(algorithm.maxSlidingWindow(new int[] {4, 4, 4}, 3)).containsExactly(4);
    }

    @Test
    void returnsAnEmptyArrayForInvalidWindows() {
        MaximumSlidingWindow algorithm = new MaximumSlidingWindow();

        assertThat(algorithm.maxSlidingWindow(null, 1)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(new int[0], 1)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(new int[] {1}, 0)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(new int[] {1}, 2)).isEmpty();
    }
}

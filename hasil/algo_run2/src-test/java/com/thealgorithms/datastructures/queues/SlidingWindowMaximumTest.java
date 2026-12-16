package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SlidingWindowMaximumTest {

    @Test
    void computesMaximumForEachWindow() {
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))
            .containsExactly(3, 3, 5, 5, 6, 7);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {4, 4, 4, 4}, 2))
            .containsExactly(4, 4, 4);
    }

    @Test
    void handlesSingleFullAndInvalidWindowSizes() {
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {-5, -2, -8}, 1))
            .containsExactly(-5, -2, -8);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {2, 7, 1}, 3)).containsExactly(7);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 2}, 3)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 2}, 0)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[0], 1)).isEmpty();
    }
}

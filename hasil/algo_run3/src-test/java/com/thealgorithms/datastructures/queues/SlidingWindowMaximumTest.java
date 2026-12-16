package com.thealgorithms.datastructures.queues;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SlidingWindowMaximumTest {

    @Test
    void computesMaximumForEachWindow() {
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))
            .containsExactly(3, 3, 5, 5, 6, 7);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {-5, -2, -2, -8}, 2)).containsExactly(-2, -2, -2);
    }

    @Test
    void handlesSingleFullAndOversizedWindows() {
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {4, 1, 9}, 1)).containsExactly(4, 1, 9);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {4, 1, 9}, 3)).containsExactly(9);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {4, 1}, 3)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {4, 1}, 0)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[0], 1)).isEmpty();
    }
}

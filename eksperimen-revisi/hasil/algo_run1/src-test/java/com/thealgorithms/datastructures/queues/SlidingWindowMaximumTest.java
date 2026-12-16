package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SlidingWindowMaximumTest {
    @Test
    void returnsMaximumForEveryWindowIncludingDuplicateValues() {
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))
            .containsExactly(3, 3, 5, 5, 6, 7);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {4, 4, 2, 4}, 2)).containsExactly(4, 4, 4);
    }

    @Test
    void handlesSingleFullAndOversizedWindows() {
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {-5, -2, -9}, 1)).containsExactly(-5, -2, -9);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {-5, -2, -9}, 3)).containsExactly(-2);
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 2}, 3)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[] {1, 2}, 0)).isEmpty();
    }
}

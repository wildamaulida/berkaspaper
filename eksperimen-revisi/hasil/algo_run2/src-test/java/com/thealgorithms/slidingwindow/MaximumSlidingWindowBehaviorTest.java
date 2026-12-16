package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MaximumSlidingWindowBehaviorTest {

    @Test
    void returnsTheMaximumForEveryOverlappingWindow() {
        MaximumSlidingWindow algorithm = new MaximumSlidingWindow();

        assertThat(algorithm.maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3))
            .containsExactly(3, 3, 5, 5, 6, 7);
        assertThat(algorithm.maxSlidingWindow(new int[] {9, 7, 5, 3}, 2)).containsExactly(9, 7, 5);
        assertThat(algorithm.maxSlidingWindow(new int[] {4, 4, 4}, 2)).containsExactly(4, 4);
    }

    @Test
    void handlesSingleElementAndFullArrayWindows() {
        MaximumSlidingWindow algorithm = new MaximumSlidingWindow();

        assertThat(algorithm.maxSlidingWindow(new int[] {-5}, 1)).containsExactly(-5);
        assertThat(algorithm.maxSlidingWindow(new int[] {-5, -2, -8}, 3)).containsExactly(-2);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 4})
    void returnsAnEmptyResultForInvalidWindowSizes(int windowSize) {
        assertThat(new MaximumSlidingWindow().maxSlidingWindow(new int[] {1, 2, 3}, windowSize)).isEmpty();
    }

    @Test
    void returnsAnEmptyResultForNullOrEmptyArrays() {
        MaximumSlidingWindow algorithm = new MaximumSlidingWindow();

        assertThat(algorithm.maxSlidingWindow(null, 1)).isEmpty();
        assertThat(algorithm.maxSlidingWindow(new int[0], 1)).isEmpty();
    }
}

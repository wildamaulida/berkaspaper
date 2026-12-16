package com.thealgorithms.datastructures.queues;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

final class SlidingWindowMaximumTest {
    @Test
    void shouldMatchPriorityQueueOracleForWindows() {
        int[][] samples = {
            {1, 3, -1, -3, 5, 3, 6, 7},
            {-8, -2, -5, -2, -10},
            {4, 4, 4, 4},
            {Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
        };
        int[] widths = {3, 2, 1, 3};

        for (int sample = 0; sample < samples.length; sample++) {
            assertThat(SlidingWindowMaximum.maxSlidingWindow(samples[sample], widths[sample]))
                .containsExactly(expectedMaxima(samples[sample], widths[sample]));
        }
    }

    @Test
    void shouldReturnNoWindowsForZeroOrOversizedWidth() {
        int[] values = {5, 1, 9};

        assertThat(SlidingWindowMaximum.maxSlidingWindow(values, 0)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(values, 4)).isEmpty();
        assertThat(SlidingWindowMaximum.maxSlidingWindow(new int[0], 1)).isEmpty();
    }

    private static int[] expectedMaxima(int[] values, int width) {
        int[] expected = new int[values.length - width + 1];
        for (int start = 0; start < expected.length; start++) {
            PriorityQueue<Integer> window = new PriorityQueue<>(java.util.Comparator.reverseOrder());
            for (int index = start; index < start + width; index++) {
                window.offer(values[index]);
            }
            expected[start] = window.remove();
        }
        return expected;
    }
}

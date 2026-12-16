package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LargestRectangleTest {
    @Test
    void matchesBruteForceForCanonicalAndBoundaryHistograms() {
        int[][] histograms = {{2, 1, 5, 6, 2, 3}, {}, {7}, {1, 2, 3, 4}, {4, 3, 2, 1}, {2, 2, 2}, {0, 0, 0}};
        for (int[] heights : histograms) {
            assertThat(LargestRectangle.largestRectangleHistogram(heights))
                .isEqualTo(Integer.toString(bruteForceLargestArea(heights)));
        }
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {2, 1, 5, 6, 2, 3})).isEqualTo("10");
    }

    private static int bruteForceLargestArea(int[] heights) {
        int best = 0;
        for (int left = 0; left < heights.length; left++) {
            int minimum = Integer.MAX_VALUE;
            for (int right = left; right < heights.length; right++) {
                minimum = Math.min(minimum, heights[right]);
                best = Math.max(best, minimum * (right - left + 1));
            }
        }
        return best;
    }
}

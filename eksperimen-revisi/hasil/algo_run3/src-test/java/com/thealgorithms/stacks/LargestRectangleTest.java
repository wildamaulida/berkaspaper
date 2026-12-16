package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LargestRectangleTest {
    @Test
    void findsLargestHistogramRectangle() {
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {2, 1, 5, 6, 2, 3})).isEqualTo("10");
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {2, 2, 2})).isEqualTo("6");
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {1, 2, 3, 4})).isEqualTo("6");
    }

    @Test
    void handlesEmptyAndZeroHeightHistograms() {
        assertThat(LargestRectangle.largestRectangleHistogram(new int[0])).isEqualTo("0");
        assertThat(LargestRectangle.largestRectangleHistogram(new int[] {0, 0})).isEqualTo("0");
    }
}

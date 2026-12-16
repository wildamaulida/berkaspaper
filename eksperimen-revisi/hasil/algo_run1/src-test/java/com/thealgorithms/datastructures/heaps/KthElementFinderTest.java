package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class KthElementFinderTest {
    @Test
    void findsLargestAndSmallestAtBothEndsAndInTheMiddle() {
        int[] values = {7, -2, 4, 4, 9};
        assertThat(KthElementFinder.findKthLargest(values, 1)).isEqualTo(9);
        assertThat(KthElementFinder.findKthLargest(values, 3)).isEqualTo(4);
        assertThat(KthElementFinder.findKthLargest(values, values.length)).isEqualTo(-2);
        assertThat(KthElementFinder.findKthSmallest(values, 1)).isEqualTo(-2);
        assertThat(KthElementFinder.findKthSmallest(values, 3)).isEqualTo(4);
        assertThat(KthElementFinder.findKthSmallest(values, values.length)).isEqualTo(9);
    }

    @Test
    void worksWithSingletonAndIntegerBoundaryValues() {
        int[] values = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertThat(KthElementFinder.findKthLargest(values, 1)).isEqualTo(Integer.MAX_VALUE);
        assertThat(KthElementFinder.findKthLargest(values, 2)).isEqualTo(Integer.MIN_VALUE);
        assertThat(KthElementFinder.findKthSmallest(new int[] {6}, 1)).isEqualTo(6);
    }
}

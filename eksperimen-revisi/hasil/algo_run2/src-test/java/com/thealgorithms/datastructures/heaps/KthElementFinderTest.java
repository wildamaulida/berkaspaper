package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class KthElementFinderTest {

    @Test
    void findsEveryRankWithDuplicatesAndNegativeValues() {
        int[] values = {8, -2, 5, 5, 1, 12, 0};
        int[] sorted = values.clone();
        Arrays.sort(sorted);

        for (int k = 1; k <= values.length; k++) {
            assertThat(KthElementFinder.findKthSmallest(values, k)).isEqualTo(sorted[k - 1]);
            assertThat(KthElementFinder.findKthLargest(values, k)).isEqualTo(sorted[sorted.length - k]);
        }
    }

    @Test
    void handlesSingletonAndEndpointRanks() {
        assertThat(KthElementFinder.findKthLargest(new int[] {7}, 1)).isEqualTo(7);
        assertThat(KthElementFinder.findKthSmallest(new int[] {7}, 1)).isEqualTo(7);
        assertThat(KthElementFinder.findKthLargest(new int[] {3, 1, 2}, 3)).isEqualTo(1);
        assertThat(KthElementFinder.findKthSmallest(new int[] {3, 1, 2}, 3)).isEqualTo(3);
    }
}

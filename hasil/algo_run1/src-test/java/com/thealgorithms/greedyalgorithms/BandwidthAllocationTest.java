package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class BandwidthAllocationTest {
    @Test
    void takesHighestValuePerDemandFirstAndAllowsPartialAllocation() {
        assertThat(BandwidthAllocation.maxValue(10, new int[] {3, 5, 7}, new int[] {10, 20, 30})).isEqualTo(42);
        assertThat(BandwidthAllocation.maxValue(4, new int[] {2, 4}, new int[] {10, 12})).isEqualTo(16);
    }

    @Test
    void returnsZeroWhenThereIsNothingToAllocate() {
        assertThat(BandwidthAllocation.maxValue(0, new int[] {2, 4}, new int[] {10, 12})).isZero();
        assertThat(BandwidthAllocation.maxValue(5, new int[0], new int[0])).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void documentedExampleShouldMatchItsClaimedMaximum() {
        assertThat(BandwidthAllocation.maxValue(10, new int[] {3, 5, 7}, new int[] {10, 20, 30})).isEqualTo(40);
    }
}

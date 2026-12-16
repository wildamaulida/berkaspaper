package com.thealgorithms.greedyalgorithms;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class BandwidthAllocationTest {

    @Test
    void maximizesValueUsingWholeAndFractionalAllocations() {
        assertThat(BandwidthAllocation.maxValue(10, new int[] {3, 5, 7}, new int[] {10, 20, 30})).isEqualTo(42);
        assertThat(BandwidthAllocation.maxValue(6, new int[] {4, 5}, new int[] {8, 20})).isEqualTo(22);
    }

    @Test
    void handlesZeroCapacityAndNoUsers() {
        assertThat(BandwidthAllocation.maxValue(0, new int[] {2}, new int[] {9})).isZero();
        assertThat(BandwidthAllocation.maxValue(10, new int[0], new int[0])).isZero();
    }

    @Test
    void rejectsValueArrayShorterThanDemandArrayByFailingAtAccess() {
        assertThatThrownBy(() -> BandwidthAllocation.maxValue(3, new int[] {1, 2}, new int[] {5}))
            .isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }
}

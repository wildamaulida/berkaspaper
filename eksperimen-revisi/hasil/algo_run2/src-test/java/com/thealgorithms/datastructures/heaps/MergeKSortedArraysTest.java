package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class MergeKSortedArraysTest {

    @Test
    void mergesSortedArraysIncludingDuplicatesAndEmptyArrays() {
        int[][] arrays = {{-3, 1, 1, 9}, {}, {-2, 4, 10}, {0, 3, 3}};

        assertThat(MergeKSortedArrays.mergeKArrays(arrays)).containsExactly(-3, -2, 0, 1, 1, 3, 3, 4, 9, 10);
    }

    @Test
    void handlesNoArraysAndArraysWithNoElements() {
        assertThat(MergeKSortedArrays.mergeKArrays(new int[0][])).isEmpty();
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{}, {}, {}})).isEmpty();
        assertThat(MergeKSortedArrays.mergeKArrays(new int[][] {{1}, {}, {2}})).containsExactly(1, 2);
    }
}

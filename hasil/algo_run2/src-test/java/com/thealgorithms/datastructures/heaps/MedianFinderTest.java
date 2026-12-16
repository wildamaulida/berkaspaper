package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MedianFinderTest {

    @Test
    void reportsMedianAfterEachInsertionAgainstSortedReference() {
        MedianFinder finder = new MedianFinder();
        List<Integer> values = new ArrayList<>();
        for (int value : List.of(5, 2, 8, 2, 10, -1, 6)) {
            values.add(value);
            finder.addNum(value);
            List<Integer> sorted = new ArrayList<>(values);
            Collections.sort(sorted);
            int middle = sorted.size() / 2;
            double expected = sorted.size() % 2 == 0 ? (sorted.get(middle - 1) + sorted.get(middle)) / 2.0 : sorted.get(middle);
            assertThat(finder.findMedian()).isEqualTo(expected);
        }
    }

    @Test
    @Tag("suspected-bug")
    void computesMedianForTwoMaximumIntegersWithoutOverflow() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(Integer.MAX_VALUE);
        finder.addNum(Integer.MAX_VALUE);

        assertThat(finder.findMedian()).isEqualTo((double) Integer.MAX_VALUE);
    }
}

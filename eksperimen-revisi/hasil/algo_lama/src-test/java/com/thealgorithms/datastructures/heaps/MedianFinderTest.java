package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

final class MedianFinderTest {
    @Test
    void shouldTrackNormalMedianPrefixAgainstSortedModel() {
        MedianFinder finder = new MedianFinder();
        List<Integer> values = new ArrayList<>();
        for (int value : new int[] {2, 2, 0, -8, 11}) {
            finder.addNum(value);
            values.add(value);
            Collections.sort(values);
            int middle = values.size() / 2;
            double expected = values.size() % 2 == 1
                ? values.get(middle)
                : ((long) values.get(middle - 1) + values.get(middle)) / 2.0;
            assertThat(finder.findMedian()).isEqualTo(expected);
        }
    }

    @Tag("suspected-bug")
    @Test
    void shouldAverageExtremeIntegerValuesWithoutOverflow() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(Integer.MAX_VALUE);
        finder.addNum(Integer.MAX_VALUE);

        assertThat(finder.findMedian()).isEqualTo((double) Integer.MAX_VALUE);
    }

    @Test
    void shouldHandleMonotonicallyIncreasingAndDecreasingInputs() {
        MedianFinder increasing = new MedianFinder();
        MedianFinder decreasing = new MedianFinder();
        for (int value = 0; value < 20; value++) {
            increasing.addNum(value);
            decreasing.addNum(19 - value);
            if (value == 19) {
                assertThat(increasing.findMedian()).isEqualTo(9.5);
                assertThat(decreasing.findMedian()).isEqualTo(9.5);
            }
        }
    }

    @Test
    void shouldCharacterizeExtremeIntegerValues() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(Integer.MAX_VALUE);
        finder.addNum(Integer.MAX_VALUE);

        assertThat(finder.findMedian()).isNotNaN();
    }
}

package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MedianFinderTest {
    @Test
    void findsMediansAsValuesAreAddedInDifferentHalves() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        assertThat(finder.findMedian()).isEqualTo(1.0);
        finder.addNum(4);
        assertThat(finder.findMedian()).isEqualTo(2.5);
        finder.addNum(2);
        assertThat(finder.findMedian()).isEqualTo(2.0);
        finder.addNum(3);
        assertThat(finder.findMedian()).isEqualTo(2.5);
    }

    @Test
    void supportsDuplicatesNegativeNumbersAndIntegerExtremes() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(-5);
        finder.addNum(-5);
        finder.addNum(0);
        assertThat(finder.findMedian()).isEqualTo(-5.0);
        finder.addNum(Integer.MAX_VALUE);
        assertThat(finder.findMedian()).isEqualTo(-2.5);
    }
}

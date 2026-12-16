package com.thealgorithms.datastructures.heaps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MedianFinderTest {
    @Test
    void tracksMedianAcrossOddEvenAndNegativeStreams() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        assertThat(finder.findMedian()).isEqualTo(1.0);
        finder.addNum(2);
        assertThat(finder.findMedian()).isEqualTo(1.5);
        finder.addNum(3);
        assertThat(finder.findMedian()).isEqualTo(2.0);
        finder.addNum(-4);
        assertThat(finder.findMedian()).isEqualTo(1.5);
        finder.addNum(2);
        assertThat(finder.findMedian()).isEqualTo(2.0);
    }

    @Test
    @Tag("suspected-bug")
    void emptyStreamShouldReportNoMedian() {
        MedianFinder finder = new MedianFinder();
        assertThatThrownBy(finder::findMedian).isInstanceOf(IllegalStateException.class);
    }

    @Test
    @Tag("suspected-bug")
    void computesTheAverageWithoutIntegerOverflow() {
        MedianFinder finder = new MedianFinder();
        finder.addNum(Integer.MAX_VALUE);
        finder.addNum(Integer.MAX_VALUE);

        assertThat(finder.findMedian()).isEqualTo((double) Integer.MAX_VALUE);
    }
}

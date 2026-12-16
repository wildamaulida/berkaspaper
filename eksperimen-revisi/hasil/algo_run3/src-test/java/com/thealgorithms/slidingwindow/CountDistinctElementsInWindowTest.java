package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CountDistinctElementsInWindowTest {

    @Test
    void countsDistinctValuesInEachOverlappingWindow() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {1, 2, 1, 3, 4, 2, 3}, 4)).containsExactly(3, 4, 4, 3);
    }

    @Test
    void countsNegativeAndRepeatedValues() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {-1, -1, 0, -1}, 2)).containsExactly(1, 2, 2);
    }

    @Test
    void supportsSingleElementAndFullArrayWindows() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {7, 7, -2}, 1)).containsExactly(1, 1, 1);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {7, 7, -2}, 3)).containsExactly(2);
    }

    @Test
    void rejectsNullEmptyAndInvalidWindowInputs() {
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(null, 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[0], 1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, 2)).isInstanceOf(IllegalArgumentException.class);
    }
}

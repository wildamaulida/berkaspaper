package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CountDistinctElementsInWindowBehaviorTest {

    @Test
    void countsDistinctValuesInEachWindowIncludingDuplicatesAndNegativeValues() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {1, 2, 1, 3, 4, 2, 3}, 4))
            .containsExactly(3, 4, 4, 3);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {-1, -1, 2, -1}, 2))
            .containsExactly(1, 2, 2);
    }

    @Test
    void handlesSingleElementAndWholeArrayWindows() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {7}, 1)).containsExactly(1);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {4, 4, 9}, 3)).containsExactly(2);
    }

    @Test
    void rejectsNullEmptyAndInvalidWindowSizes() {
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(null, 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[0], 1))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1, 2}, 0))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1, 2}, 3))
            .isInstanceOf(IllegalArgumentException.class);
    }
}

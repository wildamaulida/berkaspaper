package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class CountDistinctElementsInWindowTest {
    @Test
    void countsDistinctValuesInEachWindow() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {1, 2, 1, 3, 4, 2, 3}, 4)).containsExactly(3, 4, 4, 3);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {-1, -1, 2}, 1)).containsExactly(1, 1, 1);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {5, 5, 5}, 3)).containsExactly(1);
    }

    @Test
    void rejectsInvalidInputAndWindowSizes() {
        assertThatIllegalArgumentException().isThrownBy(() -> CountDistinctElementsInWindow.countDistinct(null, 1));
        assertThatIllegalArgumentException().isThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[0], 1));
        assertThatIllegalArgumentException().isThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, 0));
        assertThatIllegalArgumentException().isThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, 2));
    }
}

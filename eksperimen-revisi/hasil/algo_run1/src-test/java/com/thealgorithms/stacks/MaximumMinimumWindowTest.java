package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MaximumMinimumWindowTest {
    @Test
    void findsMaximumOfWindowMinimums() {
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {10, 20, 30, 50, 10, 70, 30}, 7))
            .containsExactly(0, 70, 30, 20, 10, 10, 10, 10);
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {3, 1, 2}, 3))
            .containsExactly(0, 3, 1, 1);
    }

    @Test
    @Tag("suspected-bug")
    void returnsNegativeWindowMinimumsForNegativeValues() {
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {-2, -1}, 2))
            .containsExactly(0, -1, -2);
    }
}

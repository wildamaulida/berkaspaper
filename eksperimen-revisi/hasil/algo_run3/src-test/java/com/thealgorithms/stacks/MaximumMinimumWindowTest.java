package com.thealgorithms.stacks;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MaximumMinimumWindowTest {
    @Test
    void returnsMaximumOfMinimumForEachWindowLength() {
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {10, 20, 30, 50, 10, 70, 30}, 7))
            .containsExactly(0, 70, 30, 20, 10, 10, 10, 10);
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {1, 2, 3}, 3)).containsExactly(0, 3, 2, 1);
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {1, 2, 3}, 2)).containsExactly(0, 2, 1);
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[0], 0)).containsExactly(0);
    }

    @Tag("suspected-bug")
    @Test
    void preservesNegativeWindowMinimaInsteadOfUsingZeroAsSentinel() {
        assertThat(MaximumMinimumWindow.calculateMaxOfMin(new int[] {-4, -2, -6}, 3)).containsExactly(0, -2, -4, -6);
    }
}

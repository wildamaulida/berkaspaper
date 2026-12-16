package com.thealgorithms.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CountDistinctElementsInWindowTest {
    @Test
    void countsCanonicalSingletonAndFullArrayWindows() {
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {1, 2, 1, 3, 4, 2, 3}, 4))
            .containsExactly(3, 4, 4, 3);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {-5, -5, 2}, 1)).containsExactly(1, 1, 1);
        assertThat(CountDistinctElementsInWindow.countDistinct(new int[] {3, 1, 3}, 3)).containsExactly(2);
    }

    @Test
    void seededWindowsMatchSetOracleWithoutMutatingInput() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] values = new int[1 + random.nextInt(12)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(7) - 3;
            }
            int width = 1 + random.nextInt(values.length);
            int[] original = values.clone();
            assertThat(CountDistinctElementsInWindow.countDistinct(values, width)).containsExactly(oracle(values, width));
            assertThat(values).containsExactly(original);
        }
    }

    @Test
    void invalidInputsThrowExactIllegalArgumentException() {
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(null, 1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Invalid input");
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[0], 1))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Invalid input");
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, 0))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Invalid input");
        assertThatThrownBy(() -> CountDistinctElementsInWindow.countDistinct(new int[] {1}, 2))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Invalid input");
    }

    private static int[] oracle(int[] values, int width) {
        int[] counts = new int[values.length - width + 1];
        for (int start = 0; start < counts.length; start++) {
            Set<Integer> distinct = new HashSet<>();
            for (int i = start; i < start + width; i++) {
                distinct.add(values[i]);
            }
            counts[start] = distinct.size();
        }
        return counts;
    }
}

package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class CombinationTest {
    @Test
    void generatesSortedUniqueSetsAndLeavesInputUnchanged() {
        Integer[] values = {3, 1, 2};

        assertThat(Combination.combination(values, 2)).containsExactly(
            setOf(1, 2), setOf(1, 3), setOf(2, 3));
        assertThat(values).containsExactly(3, 1, 2);
    }

    @Test
    void handlesSingletonEmptyAndOversizedCombinationLengths() {
        assertThat(Combination.combination(new Integer[] {2, 1}, 1)).containsExactly(setOf(1), setOf(2));
        assertThat(Combination.combination(new Integer[] {1, 2}, 0)).isEmpty();
        assertThat(Combination.combination(new Integer[] {1}, 2)).isEmpty();
    }

    @Test
    void rejectsNegativeCombinationLength() {
        assertThatIllegalArgumentException().isThrownBy(() -> Combination.combination(new Integer[] {1}, -1));
    }

    private static TreeSet<Integer> setOf(Integer... values) {
        return new TreeSet<>(java.util.Arrays.asList(values));
    }
}

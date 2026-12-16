package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class CombinationTest {
    @Test
    @Timeout(2)
    void generatesAllRequestedSubsetsAndDoesNotMutateInput() {
        Integer[] input = {4, 1, 3, 2};

        List<TreeSet<Integer>> result = Combination.combination(input, 2);

        assertThat(result).hasSize(6);
        assertThat(new HashSet<>(result)).hasSameSizeAs(result);
        assertThat(result).allSatisfy(combination -> assertThat(combination).hasSize(2));
        assertThat(input).containsExactly(4, 1, 3, 2);
        assertThat(Combination.combination(input, 0)).isEmpty();
        assertThat(Combination.combination(input, 5)).isEmpty();
    }

    @Test
    void rejectsNegativeLengthWithExactException() {
        assertThatThrownBy(() -> Combination.combination(new Integer[] {1, 2}, -1))
            .isExactlyInstanceOf(IllegalArgumentException.class)
            .hasMessage("The combination length cannot be negative.");
    }
}

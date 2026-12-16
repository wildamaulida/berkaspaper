package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class SubsequenceFinderTest {
    @Test
    @Timeout(2)
    void generatesAllEightDistinctSubsequencesInSourceOrder() {
        List<List<Integer>> subsequences = SubsequenceFinder.generateAll(List.of(2, 5, 9));

        assertThat(subsequences).hasSize(8);
        assertThat(new HashSet<>(subsequences)).hasSameSizeAs(subsequences);
        assertThat(subsequences).contains(List.of(), List.of(2), List.of(5), List.of(9), List.of(2, 5, 9));
        assertThat(subsequences).allSatisfy(subsequence -> {
            int previousIndex = -1;
            for (Integer value : subsequence) {
                int index = List.of(2, 5, 9).indexOf(value);
                assertThat(index).isGreaterThan(previousIndex);
                previousIndex = index;
            }
        });
    }

    @Test
    @Timeout(2)
    void treatsEmptyInputAsOneEmptySubsequence() {
        assertThat(SubsequenceFinder.generateAll(List.of())).containsExactly(List.of());
    }
}

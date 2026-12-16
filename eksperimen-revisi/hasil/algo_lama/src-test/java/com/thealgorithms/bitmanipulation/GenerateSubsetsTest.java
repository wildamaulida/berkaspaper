package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

final class GenerateSubsetsTest {
    @Test
    void generatesExactlyEverySubsetForSmallSets() {
        for (int length = 0; length <= 10; length++) {
            int[] set = new int[length];
            for (int index = 0; index < length; index++) {
                set[index] = index - 3;
            }
            List<List<Integer>> expected = new ArrayList<>();
            for (int mask = 0; mask < (1 << length); mask++) {
                List<Integer> subset = new ArrayList<>();
                for (int index = 0; index < length; index++) {
                    if ((mask & (1 << index)) != 0) {
                        subset.add(set[index]);
                    }
                }
                expected.add(subset);
            }
            assertThat(GenerateSubsets.generateSubsets(set)).isEqualTo(expected);
        }
    }

    @Test
    void preservesOrderAndDuplicateValuesAndRejectsNull() {
        assertThat(GenerateSubsets.generateSubsets(new int[] {4, 4}))
            .containsExactly(List.of(), List.of(4), List.of(4), List.of(4, 4));
        assertThatThrownBy(() -> GenerateSubsets.generateSubsets(null))
            .isInstanceOf(NullPointerException.class);
    }
}

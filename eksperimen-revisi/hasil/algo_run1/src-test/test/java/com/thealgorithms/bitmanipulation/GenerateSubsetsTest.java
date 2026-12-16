package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class GenerateSubsetsTest {
    @Test
    void enumeratesSubsetsInMaskOrderWithInputElementOrder() {
        assertThat(GenerateSubsets.generateSubsets(new int[] {1, 2}))
            .containsExactly(List.of(), List.of(1), List.of(2), List.of(1, 2));
        assertThat(GenerateSubsets.generateSubsets(new int[0])).containsExactly(List.of());
        assertThat(GenerateSubsets.generateSubsets(new int[] {7})).containsExactly(List.of(), List.of(7));
    }
}

package com.thealgorithms.backtracking;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubsequenceFinderTest {
    @Test
    void generatesEverySubsequenceInExcludeThenIncludeOrder() {
        List<String> input = List.of("a", "b");

        assertThat(SubsequenceFinder.generateAll(input)).containsExactly(
            List.of(), List.of("b"), List.of("a"), List.of("a", "b"));
        assertThat(input).containsExactly("a", "b");
    }

    @Test
    void emptySequenceHasOneEmptySubsequence() {
        assertThat(SubsequenceFinder.generateAll(List.of())).containsExactly(List.of());
    }
}

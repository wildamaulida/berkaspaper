package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import org.junit.jupiter.api.Test;

class StringMatchFiniteAutomataTest {

    @Test
    void returnsEveryOverlappingOccurrenceInSortedOrder() {
        assertThat(StringMatchFiniteAutomata.searchPattern("ababa", "aba")).isEqualTo(Set.of(0, 2));
    }

    @Test
    void returnsNoMatchForAbsentPattern() {
        assertThat(StringMatchFiniteAutomata.searchPattern("abcdef", "xyz")).isEmpty();
    }
}

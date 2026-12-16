package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import org.junit.jupiter.api.Test;

class StringMatchFiniteAutomataTest {
    @Test
    void findsOverlappingMatchesAndReturnsSortedPositions() {
        assertThat(StringMatchFiniteAutomata.searchPattern("AAAAA", "AA")).containsExactly(0, 1, 2, 3);
        assertThat(StringMatchFiniteAutomata.searchPattern("ABABDABACDABABCABAB", "ABABCABAB"))
            .containsExactly(10);
        assertThat(StringMatchFiniteAutomata.searchPattern("abc", "z")).isEmpty();
        assertThat(StringMatchFiniteAutomata.searchPattern("a", "long")).isEqualTo(Set.of());
    }

    @Test
    void matchesUtf16SurrogatesAsTheJavaStringIndicesDo() {
        assertThat(StringMatchFiniteAutomata.searchPattern("😀😀", "😀")).containsExactly(0, 2);
        assertThat(StringMatchFiniteAutomata.searchPattern("x😀y", "😀")).containsExactly(1);
    }
}

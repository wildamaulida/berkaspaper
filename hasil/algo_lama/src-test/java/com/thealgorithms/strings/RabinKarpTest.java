package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RabinKarpTest {
    @Test
    void findsOverlappingOccurrencesAndHandlesEmptyOrLongPatterns() {
        assertThat(RabinKarp.search("aaaaa", "aa")).containsExactly(0, 1, 2, 3);
        assertThat(RabinKarp.search("hello world", "world")).containsExactly(6);
        assertThat(RabinKarp.search("abc", "z")).isEmpty();
        assertThat(RabinKarp.search("a", "abc")).isEqualTo(List.of());
        assertThat(RabinKarp.search("abc", "")).isEmpty();
        assertThat(RabinKarp.search(null, "a")).isEmpty();
        assertThat(RabinKarp.search("abc", null)).isEmpty();
    }

    @Test
    void customModulusAndUtf16MatchingAgreeWithDirectSearch() {
        assertThat(RabinKarp.search("banana", "ana", 101)).containsExactly(1, 3);
        assertThat(RabinKarp.search("😀😀", "😀")).containsExactly(0, 2);
    }
}

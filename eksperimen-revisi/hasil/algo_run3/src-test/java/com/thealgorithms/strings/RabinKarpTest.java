package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RabinKarpTest {

    @Test
    void findsOverlappingMatchesWithDefaultAndCustomModulus() {
        assertThat(RabinKarp.search("aaaa", "aa")).containsExactly(0, 1, 2);
        assertThat(RabinKarp.search("ababa", "aba", 7)).containsExactly(0, 2);
    }

    @Test
    void handlesAbsentEmptyNullAndTooLongPatterns() {
        assertThat(RabinKarp.search("abc", "z")).isEmpty();
        assertThat(RabinKarp.search("abc", "abcd")).isEqualTo(List.of());
        assertThat(RabinKarp.search("abc", "")).isEmpty();
        assertThat(RabinKarp.search(null, "a")).isEmpty();
    }
}

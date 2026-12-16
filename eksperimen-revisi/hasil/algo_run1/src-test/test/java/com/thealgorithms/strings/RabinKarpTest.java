package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class RabinKarpTest {
    @Test
    void findsOverlappingOccurrencesAndVerifiesHashCollisions() {
        assertThat(RabinKarp.search("aaaaa", "aa")).containsExactly(0, 1, 2, 3);
        assertThat(RabinKarp.search("abca", "bc", 1)).containsExactly(1);
        assertThat(RabinKarp.search("abc", "xyz")).isEmpty();
    }

    @Test
    void handlesNullEmptyAndTooLongPatterns() {
        assertThat(RabinKarp.search(null, "a")).isEqualTo(List.of());
        assertThat(RabinKarp.search("abc", null)).isEmpty();
        assertThat(RabinKarp.search("abc", "")).isEmpty();
        assertThat(RabinKarp.search("a", "ab")).isEmpty();
    }
}

package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class KMPTest {

    @Test
    void reportsOverlappingOccurrences() {
        assertThat(KMP.kmpMatcher("ababa", "aba")).containsExactly(0, 2);
        assertThat(KMP.kmpMatcher("aaaa", "aa")).containsExactly(0, 1, 2);
    }

    @Test
    void returnsNoOccurrencesForMissingEmptyOrNullNeedles() {
        assertThat(KMP.kmpMatcher("abc", "z")).isEmpty();
        assertThat(KMP.kmpMatcher("abc", "")).isEqualTo(List.of());
        assertThat(KMP.kmpMatcher(null, "a")).isEmpty();
    }
}

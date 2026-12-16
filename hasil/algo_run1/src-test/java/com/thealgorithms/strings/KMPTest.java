package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class KMPTest {
    @Test
    void findsOverlappingOccurrencesAcrossFallbacks() {
        assertThat(KMP.kmpMatcher("abababac", "ababac")).containsExactly(2);
        assertThat(KMP.kmpMatcher("aaaa", "aa")).containsExactly(0, 1, 2);
        assertThat(KMP.kmpMatcher("abcdef", "xyz")).isEmpty();
    }

    @Test
    void emptyOrNullInputsReturnNoOccurrences() {
        assertThat(KMP.kmpMatcher(null, "a")).isEqualTo(List.of());
        assertThat(KMP.kmpMatcher("abc", null)).isEmpty();
        assertThat(KMP.kmpMatcher("abc", "")).isEmpty();
    }
}

package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class KMPTest {
    @ParameterizedTest
    @NullAndEmptySource
    void nullOrEmptyNeedlesAndNullTextHaveNoMatches(String needle) {
        assertThat(KMP.kmpMatcher("abc", needle)).isEmpty();
        assertThat(KMP.kmpMatcher(null, "a")).isEmpty();
    }

    @Test
    void findsOverlappingMatchesAndHandlesBoundaryLengthsAndSurrogates() {
        assertThat(KMP.kmpMatcher("aaaaa", "aa")).containsExactly(0, 1, 2, 3);
        assertThat(KMP.kmpMatcher("abc", "abc")).containsExactly(0);
        assertThat(KMP.kmpMatcher("ab", "abc")).isEqualTo(List.of());
        assertThat(KMP.kmpMatcher("😀😀", "😀")).containsExactly(0, 2);
        assertThat(KMP.kmpMatcher("ab", "x")).isEmpty();
    }
}

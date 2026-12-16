package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HorspoolSearchTest {
    @Test
    void findsFirstMatchAndExposesComparisonCount() {
        assertThat(HorspoolSearch.findFirst("needle", "hay needle hay")).isEqualTo(4);
        assertThat(HorspoolSearch.getLastComparisons()).isPositive();
        assertThat(HorspoolSearch.findFirst("xyz", "abcdef")).isEqualTo(-1);
        assertThat(HorspoolSearch.getLastComparisons()).isPositive();
        assertThat(HorspoolSearch.findFirst("", "abc")).isEqualTo(-1);
        assertThat(HorspoolSearch.getLastComparisons()).isZero();
    }

    @Test
    void supportsCaseInsensitiveMatchingAndPatternLongerThanText() {
        assertThat(HorspoolSearch.findFirstInsensitive("AbC", "xxaBc")).isEqualTo(2);
        assertThat(HorspoolSearch.findFirstInsensitive("abcdef", "abc")).isEqualTo(-1);
    }
}

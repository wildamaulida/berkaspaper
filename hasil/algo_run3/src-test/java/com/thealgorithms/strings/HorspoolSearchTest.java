package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HorspoolSearchTest {

    @Test
    void findsFirstMatchAndTracksComparisons() {
        assertThat(HorspoolSearch.findFirst("needle", "hay needle hay")).isEqualTo(4);
        assertThat(HorspoolSearch.getLastComparisons()).isPositive();
    }

    @Test
    void supportsCaseInsensitiveSearchAndNoMatchCases() {
        assertThat(HorspoolSearch.findFirstInsensitive("AbC", "xxaBc")).isEqualTo(2);
        assertThat(HorspoolSearch.findFirst("z", "abc")).isEqualTo(-1);
        assertThat(HorspoolSearch.findFirst("", "abc")).isEqualTo(-1);
    }
}

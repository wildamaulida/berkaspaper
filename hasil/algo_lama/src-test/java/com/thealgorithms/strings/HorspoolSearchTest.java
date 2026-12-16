package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HorspoolSearchTest {
    @Test
    void findsFirstMatchWithExactAndInsensitiveVariants() {
        assertThat(HorspoolSearch.findFirst("needle", "hay needle needle")).isEqualTo(4);
        assertThat(HorspoolSearch.findFirst("NEEDLE", "hay needle")).isEqualTo(-1);
        assertThat(HorspoolSearch.findFirstInsensitive("NEEDLE", "hay needle")).isEqualTo(4);
        assertThat(HorspoolSearch.findFirst("long", "short")).isEqualTo(-1);
        assertThat(HorspoolSearch.findFirst("", "anything")).isEqualTo(-1);
    }

    @Test
    void exposesComparisonsFromMostRecentSearchAndHandlesLengthOne() {
        assertThat(HorspoolSearch.findFirst("a", "ba")).isEqualTo(1);
        assertThat(HorspoolSearch.getLastComparisons()).isPositive();
        assertThat(HorspoolSearch.findFirst("z", "")).isEqualTo(-1);
        assertThat(HorspoolSearch.getLastComparisons()).isZero();
    }
}

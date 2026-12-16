package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ZAlgorithmTest {

    @Test
    void computesZValuesAndSearchesForFirstMatch() {
        int[] z = ZAlgorithm.zFunction("aabcaabxaaaz");
        assertThat(z[0]).isZero();
        assertThat(z[1]).isEqualTo(1);
        assertThat(z[4]).isEqualTo(3);
        assertThat(ZAlgorithm.search("ababa", "aba")).isZero();
        assertThat(ZAlgorithm.search("abcdef", "xy")).isEqualTo(-1);
    }

    @Test
    void supportsEmptyZInput() {
        assertThat(ZAlgorithm.zFunction("")).isEmpty();
    }
}

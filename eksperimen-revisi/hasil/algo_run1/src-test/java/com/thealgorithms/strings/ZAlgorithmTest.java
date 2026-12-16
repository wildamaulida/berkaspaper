package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ZAlgorithmTest {
    @Test
    void computesZValuesAndSearchesPattern() {
        assertThat(ZAlgorithm.zFunction("aabcaabxaaaz")).containsExactly(0, 1, 0, 0, 3, 1, 0, 0, 2, 2, 1, 0);
        assertThat(ZAlgorithm.search("ababcabc", "abc")).isEqualTo(2);
        assertThat(ZAlgorithm.search("abcdef", "xyz")).isEqualTo(-1);
        assertThat(ZAlgorithm.zFunction("")).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void separatorCharactersInTextDoNotCreateFalseMatch() {
        assertThat(ZAlgorithm.search("a$b", "$")).isEqualTo(1);
    }
}

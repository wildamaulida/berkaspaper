package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ZAlgorithmTest {
    @Test
    void computesCanonicalZValuesAndSearchPositions() {
        assertThat(ZAlgorithm.zFunction("aabcaabxaaaz"))
            .containsExactly(0, 1, 0, 0, 3, 1, 0, 0, 2, 2, 1, 0);
        assertThat(ZAlgorithm.zFunction("")).isEmpty();
        assertThat(ZAlgorithm.search("aaaaa", "aa")).isEqualTo(0);
        assertThat(ZAlgorithm.search("abc", "bc")).isEqualTo(1);
        assertThat(ZAlgorithm.search("abc", "z")).isEqualTo(-1);
        assertThat(ZAlgorithm.search("😀x😀", "😀")).isZero();
    }

    @Test
    void nullInputsFailNaturally() {
        assertThatThrownBy(() -> ZAlgorithm.zFunction(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    @Tag("suspected-bug")
    void delimiterCharactersInPatternMustNotCreateFalseMatches() {
        assertThat(ZAlgorithm.search("x", "$")).isEqualTo(-1);
    }

    @Test
    @Tag("suspected-bug")
    void searchShouldRejectNullTextRatherThanSearchItsStringRepresentation() {
        assertThatThrownBy(() -> ZAlgorithm.search(null, "a")).isInstanceOf(NullPointerException.class);
    }
}

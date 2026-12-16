package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class IsomorphicTest {
    @Test
    void checksOneToOneCharacterMappingsAndUtf16Units() {
        assertThat(Isomorphic.areIsomorphic("", "")).isTrue();
        assertThat(Isomorphic.areIsomorphic("a", "b")).isTrue();
        assertThat(Isomorphic.areIsomorphic("egg", "add")).isTrue();
        assertThat(Isomorphic.areIsomorphic("foo", "bar")).isFalse();
        assertThat(Isomorphic.areIsomorphic("ab", "aa")).isFalse();
        assertThat(Isomorphic.areIsomorphic("😀😀", "😃😃")).isTrue();
    }

    @Test
    void rejectsNullAndUnequalStringsWithTheNaturalExceptions() {
        assertThatThrownBy(() -> Isomorphic.areIsomorphic(null, "a")).isInstanceOf(NullPointerException.class);
        assertThat(Isomorphic.areIsomorphic("a", "ab")).isFalse();
    }
}

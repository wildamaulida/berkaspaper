package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class IsomorphicTest {

    @Test
    void enforcesConsistentOneToOneCharacterMapping() {
        assertThat(Isomorphic.areIsomorphic("egg", "add")).isTrue();
        assertThat(Isomorphic.areIsomorphic("foo", "bar")).isFalse();
        assertThat(Isomorphic.areIsomorphic("ab", "cc")).isFalse();
        assertThat(Isomorphic.areIsomorphic("ab", "c")).isFalse();
        assertThat(Isomorphic.areIsomorphic("", "")).isTrue();
    }
}

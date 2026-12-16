package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CharactersSameTest {

    @Test
    void checksEveryCharacterAndTreatsEmptyAsUniform() {
        assertThat(CharactersSame.isAllCharactersSame("xxxx")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("xy")).isFalse();
    }
}

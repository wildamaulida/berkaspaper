package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class CharactersSameTest {
    @ParameterizedTest
    @NullAndEmptySource
    void emptyStringHasNoDisagreeingCharactersAndNullIsNotAccepted(String input) {
        if (input == null) {
            assertThatThrownBy(() -> CharactersSame.isAllCharactersSame(input)).isInstanceOf(NullPointerException.class);
        } else {
            assertThat(CharactersSame.isAllCharactersSame(input)).isTrue();
        }
    }

    @Test
    void comparesSingleAndMultipleUtf16Characters() {
        assertThat(CharactersSame.isAllCharactersSame("x")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("aaaa")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("aab")).isFalse();
        assertThat(CharactersSame.isAllCharactersSame("éé")).isTrue();
        assertThat(CharactersSame.isAllCharactersSame("éa")).isFalse();
    }

    @Test
    @Tag("suspected-bug")
    void shouldCompareSupplementaryCharactersAsCodePoints() {
        assertThat(CharactersSame.isAllCharactersSame("😀😀")).isTrue();
    }
}

package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class PhoneticAlphabetConverterTest {
    @Test
    void shouldTranslateLettersDigitsWhitespaceAndPunctuation() {
        assertThat(PhoneticAlphabetConverter.textToPhonetic("A1 B2!"))
            .isEqualTo("Alpha One Bravo Two !");
        assertThat(PhoneticAlphabetConverter.textToPhonetic("xyz")).isEqualTo("X-ray Yankee Zulu");
        assertThat(PhoneticAlphabetConverter.textToPhonetic(" \t")).isEmpty();
    }

    @Test
    void shouldRejectNullInput() {
        assertThatThrownBy(() -> PhoneticAlphabetConverter.textToPhonetic(null))
            .isInstanceOf(NullPointerException.class);
    }
}

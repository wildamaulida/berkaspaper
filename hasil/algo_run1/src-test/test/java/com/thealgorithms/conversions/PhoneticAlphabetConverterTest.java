package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PhoneticAlphabetConverterTest {
    @Test
    void convertsLettersDigitsAndWhitespace() {
        assertThat(PhoneticAlphabetConverter.textToPhonetic("A1B2"))
            .isEqualTo("Alpha One Bravo Two");
        assertThat(PhoneticAlphabetConverter.textToPhonetic("hello world"))
            .isEqualTo("Hotel Echo Lima Lima Oscar Whiskey Oscar Romeo Lima Delta");
    }

    @Test
    void retainsUnmappedPunctuationAndHandlesEmptyText() {
        assertThat(PhoneticAlphabetConverter.textToPhonetic("A!")).isEqualTo("Alpha !");
        assertThat(PhoneticAlphabetConverter.textToPhonetic("")).isEmpty();
    }
}

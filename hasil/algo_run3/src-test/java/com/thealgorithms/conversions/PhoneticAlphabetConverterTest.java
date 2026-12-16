package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PhoneticAlphabetConverterTest {

    @Test
    void convertsLettersDigitsAndPreservesOtherCharacters() {
        assertThat(PhoneticAlphabetConverter.textToPhonetic("A1 B?"))
            .isEqualTo("Alpha One Bravo ?");
        assertThat(PhoneticAlphabetConverter.textToPhonetic("")).isEmpty();
    }
}

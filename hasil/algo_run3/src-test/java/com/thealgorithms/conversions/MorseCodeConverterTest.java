package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MorseCodeConverterTest {

    @Test
    void convertsLettersAndSeparatesWords() {
        String morse = "... --- ... | .... . .-.. .--.";
        assertThat(MorseCodeConverter.textToMorse("SOS HELP")).isEqualTo(morse);
        assertThat(MorseCodeConverter.morseToText(morse)).isEqualTo("SOS HELP");
    }

    @Test
    void acceptsLowercaseText() {
        assertThat(MorseCodeConverter.textToMorse("e")).isEqualTo(".");
        assertThat(MorseCodeConverter.morseToText(".")).isEqualTo("E");
        assertThat(MorseCodeConverter.textToMorse("")).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void decodesAnEmptyMessageToEmptyText() {
        assertThat(MorseCodeConverter.morseToText("")).isEmpty();
    }
}

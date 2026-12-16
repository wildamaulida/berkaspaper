package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MorseCodeConverterTest {
    @Test
    void convertsTextAndMorseIncludingWordSeparators() {
        String expected = ".... . .-.. .-.. --- | .-- --- .-. .-.. -..";
        assertThat(MorseCodeConverter.textToMorse("hello world")).isEqualTo(expected);
        assertThat(MorseCodeConverter.morseToText(expected)).isEqualTo("HELLO WORLD");
        assertThat(MorseCodeConverter.textToMorse("SOS")).isEqualTo("... --- ...");
    }

    @Test
    void representsUnknownMorseAsQuestionMark() {
        assertThat(MorseCodeConverter.morseToText("..--")).isEqualTo("?");
    }
}

package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class MorseCodeConverterTest {
    @Test
    void shouldEncodeAndDecodeLettersAndWordSeparators() {
        String encoded = ".... . .-.. .-.. --- | .-- --- .-. .-.. -..";
        assertThat(MorseCodeConverter.textToMorse("hello world")).isEqualTo(encoded);
        assertThat(MorseCodeConverter.morseToText(encoded)).isEqualTo("HELLO WORLD");
        assertThat(MorseCodeConverter.textToMorse("SOS")).isEqualTo("... --- ...");
        assertThat(MorseCodeConverter.morseToText("... --- ...")).isEqualTo("SOS");
    }

    @Test
    void shouldUseEmptyAndQuestionMarkFallbacksForUnsupportedSymbols() {
        assertThat(MorseCodeConverter.textToMorse("A1!")).isEqualTo(".-");
        assertThat(MorseCodeConverter.morseToText("... --- ... ..--..")).isEqualTo("SOS?");
        assertThat(MorseCodeConverter.textToMorse("")).isEmpty();
        assertThat(MorseCodeConverter.morseToText("")).isEqualTo("?");
    }

    @Test
    void shouldRejectNullInputs() {
        assertThatThrownBy(() -> MorseCodeConverter.textToMorse(null)).isInstanceOf(NullPointerException.class);
        assertThatThrownBy(() -> MorseCodeConverter.morseToText(null)).isInstanceOf(NullPointerException.class);
    }
}

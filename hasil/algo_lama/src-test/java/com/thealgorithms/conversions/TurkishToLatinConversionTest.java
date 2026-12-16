package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

final class TurkishToLatinConversionTest {
    @Test
    void shouldTransliterateTurkishCharactersAndPreserveOtherText() {
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("İstanbul, İzmir; ığüşöç"))
            .isEqualTo("Istanbul, Izmir; igusoc");
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("Hello 123!")).isEqualTo("Hello 123!");
    }

    @Test
    void shouldRejectNullInput() {
        assertThatThrownBy(() -> TurkishToLatinConversion.convertTurkishToLatin(null))
            .isInstanceOf(NullPointerException.class);
    }
}

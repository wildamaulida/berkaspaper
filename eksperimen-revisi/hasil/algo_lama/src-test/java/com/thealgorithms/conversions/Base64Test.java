package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.junit.jupiter.api.Test;

final class Base64Test {
    @Test
    void shouldMatchJdkEncoderAndDecoderForByteArrays() {
        Random random = new Random(6401);
        for (int length = 0; length < 40; length++) {
            byte[] bytes = new byte[length];
            random.nextBytes(bytes);
            String encoded = java.util.Base64.getEncoder().encodeToString(bytes);
            assertThat(Base64.encode(bytes)).isEqualTo(encoded);
            assertThat(Base64.decode(encoded)).containsExactly(bytes);
        }
        assertThat(Base64.encode(new byte[0])).isEmpty();
        assertThat(Base64.decode("")).isEmpty();
    }

    @Test
    void shouldRoundTripUtf8TextIncludingNonAsciiCharacters() {
        String text = "Hello, 世界 🌐";
        assertThat(Base64.decodeToString(Base64.encode(text))).isEqualTo(text);
        assertThat(Base64.encode(text))
            .isEqualTo(java.util.Base64.getEncoder().encodeToString(text.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void shouldReportNullLengthPaddingAndCharacterErrors() {
        assertThatThrownBy(() -> Base64.encode((byte[]) null))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Input cannot be null");
        assertThatThrownBy(() -> Base64.decode("A"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid Base64 input length; must be multiple of 4");
        assertThatThrownBy(() -> Base64.decode("AA$="))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("Invalid Base64 character: $");
        assertThatThrownBy(() -> Base64.decode("=AAA"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Padding '=' can only appear at the end (last 1 or 2 characters)");
    }
}

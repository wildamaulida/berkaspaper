package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class Base64Test {

    @Test
    void encodesAndDecodesAllPaddingLengths() {
        assertThat(Base64.encode("Man")).isEqualTo("TWFu");
        assertThat(Base64.encode("M")).isEqualTo("TQ==");
        assertThat(Base64.encode("Ma")).isEqualTo("TWE=");
        assertThat(Base64.decodeToString("TWE=")).isEqualTo("Ma");
        assertThat(Base64.decode("AP8=")).containsExactly((byte) 0, (byte) 0xff);
        assertThat(Base64.decode("")).isEmpty();
    }

    @Test
    void handlesUtf8AndRejectsNullOrMalformedInputs() {
        String text = "café";
        assertThat(Base64.decodeToString(Base64.encode(text))).isEqualTo(text);
        assertThat(Base64.encode("é".getBytes(StandardCharsets.UTF_8))).isEqualTo("w6k=");
        assertThatThrownBy(() -> Base64.encode((byte[]) null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Base64.decode("A")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Base64.decode("T?==")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Base64.decode("A===")).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void coversEmptyInputAllCharacterGroupsAndBothPaddingPositions() {
        assertThat(Base64.encode(new byte[0])).isEmpty();
        assertThat(Base64.decode("YWJj")).containsExactly((byte) 'a', (byte) 'b', (byte) 'c');
        assertThat(Base64.decode("TQ==")).containsExactly((byte) 'M');
        assertThat(Base64.decode("ab1+")).hasSize(3);
        assertThat(Base64.decode("///+")).hasSize(3);
        assertThatThrownBy(() -> Base64.decodeToString(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsNonPaddingCharactersAfterPadding() {
        assertThatThrownBy(() -> Base64.decode("AA=A")).isInstanceOf(IllegalArgumentException.class);
    }
}

package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class Base64Test {
    @Test
    void encodesAndDecodesBytesAndUtf8Strings() {
        assertThat(Base64.encode("Man")).isEqualTo("TWFu");
        assertThat(Base64.encode("")).isEmpty();
        assertThat(Base64.encode("M")).isEqualTo("TQ==");
        assertThat(Base64.encode("Ma")).isEqualTo("TWE=");
        assertThat(Base64.encode(new byte[] {0, 0, 0, 0})).isEqualTo("AAAAAA==");
        assertThat(Base64.decode("TWE=")).containsExactly((byte) 'M', (byte) 'a');
        assertThat(Base64.decode("TQ==")).containsExactly((byte) 'M');
        assertThat(Base64.decode("+/8=")).containsExactly((byte) 0xfb, (byte) 0xff);
        assertThat(Base64.encode(new byte[] {(byte) 0xff})).isEqualTo("/w==");
        assertThat(Base64.decodeToString("w6k=")).isEqualTo("é");
        assertThat(Base64.decode("")).isEmpty();
    }

    @Test
    void decodesUnpaddedFourCharacterGroupIntoThreeBytes() {
        assertThat(Base64.decode("TWFu")).containsExactly((byte) 'M', (byte) 'a', (byte) 'n');
    }

    @Test
    void rejectsNullMalformedLengthPaddingAndCharacters() {
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.encode((byte[]) null));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.encode((String) null));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode("abc"));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode(null));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decodeToString(null));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode("A=AA"));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode("A==="));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode("A==A"));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode("!!!!"));
        assertThatIllegalArgumentException().isThrownBy(() -> Base64.decode("AA?="));
    }
}

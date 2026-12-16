package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

final class AnyBaseToAnyBaseTest {
    @Test
    void shouldConvertBetweenBasesAndValidateDigits() {
        assertThat(AnyBaseToAnyBase.base2base("101101", 2, 16)).isEqualTo("2D");
        assertThat(AnyBaseToAnyBase.base2base("Z", 36, 10)).isEqualTo("35");
        assertThat(AnyBaseToAnyBase.base2base("0", 10, 2)).isEqualTo("0");
        assertThat(AnyBaseToAnyBase.validForBase("10AF", 16)).isTrue();
        assertThat(AnyBaseToAnyBase.validForBase("10af", 16)).isFalse();
        assertThat(AnyBaseToAnyBase.validForBase("", 2)).isTrue();
    }

    @Test
    void shouldRunMainAndRestoreStandardStreams() throws Exception {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("1010 2 16\n".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

            AnyBaseToAnyBase.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        assertThat(System.in).isSameAs(originalIn);
        assertThat(System.out).isSameAs(originalOut);
        assertThat(output.toString(StandardCharsets.UTF_8))
            .isEqualTo("Enter number: Enter beginning base (between 2 and 36): "
                + "Enter end base (between 2 and 36): A" + System.lineSeparator());
    }
}

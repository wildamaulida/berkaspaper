package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class AnyBaseToAnyBaseTest {
    @Test
    void validatesDigitsAndConvertsBetweenBases() {
        assertThat(AnyBaseToAnyBase.validForBase("10AF", 16)).isTrue();
        assertThat(AnyBaseToAnyBase.validForBase("102", 2)).isFalse();
        assertThat(AnyBaseToAnyBase.validForBase("", 2)).isTrue();
        assertThat(AnyBaseToAnyBase.base2base("2A", 16, 2)).isEqualTo("101010");
        assertThat(AnyBaseToAnyBase.base2base("0", 10, 8)).isEqualTo("0");
        assertThat(AnyBaseToAnyBase.base2base("Z", 36, 16)).isEqualTo("23");
    }

    @Test
    void acceptsUppercaseDigitsThroughTheLargestSupportedBase() {
        assertThat(AnyBaseToAnyBase.validForBase("Z", 36)).isTrue();
    }

    @Test
    void mainRetriesInvalidDigitsAndDestinationBase() throws Exception {
        var originalInput = System.in;
        var originalOutput = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("102 2 101 37 101 2 37 101 2 1 101 2 10".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            AnyBaseToAnyBase.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).contains("number is invalid", "Invalid base!", "5");
    }

    @Test
    void mainRecoversFromNonNumericBaseInput() throws Exception {
        var originalInput = System.in;
        var originalOutput = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("101 x 101 2 10".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            AnyBaseToAnyBase.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertThat(output.toString(StandardCharsets.UTF_8)).contains("Invalid input.", "5");
    }

    @Test
    void convertsDecimalDigitsToLettersInHigherOutputBases() {
        assertThat(AnyBaseToAnyBase.base2base("255", 10, 16)).isEqualTo("FF");
        assertThat(AnyBaseToAnyBase.validForBase("10", 2)).isTrue();
    }
}

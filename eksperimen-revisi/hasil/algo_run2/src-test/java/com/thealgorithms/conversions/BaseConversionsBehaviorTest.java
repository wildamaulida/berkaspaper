package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BaseConversionsBehaviorTest {

    @Test
    void affineTransformationsCanBeInvertedAndComposed() {
        AffineConverter celsiusToFahrenheit = new AffineConverter(1.8, 32);
        assertThat(celsiusToFahrenheit.convert(100)).isEqualTo(212);
        assertThat(celsiusToFahrenheit.invert().convert(212)).isEqualTo(100);
        assertThat(new AffineConverter(2, 3).compose(new AffineConverter(4, 5)).convert(2)).isEqualTo(29);
        assertThrows(IllegalArgumentException.class, () -> new AffineConverter(Double.NaN, 0));
        assertThrows(IllegalArgumentException.class, () -> new AffineConverter(1, Double.NaN));
        assertThrows(AssertionError.class, () -> new AffineConverter(0, 3).invert());
    }

    @ParameterizedTest
    @CsvSource({"1010,2,10", "FF,16,255", "Z,36,35", "0,10,0"})
    void arbitraryBaseConversionHasIndependentExpectedValues(String number, int from, int expected) {
        assertThat(AnyBaseToAnyBase.validForBase(number, from)).isTrue();
        assertThat(AnyBaseToAnyBase.base2base(number, from, 10)).isEqualTo(Integer.toString(expected));
    }

    @Test
    void arbitraryBaseValidationAndConversionRejectInvalidDigits() {
        assertThat(AnyBaseToAnyBase.validForBase("102", 2)).isFalse();
        assertThat(AnyBaseToAnyBase.validForBase("a", 16)).isFalse();
        assertThat(AnyBaseToAnyBase.base2base("255", 10, 16)).isEqualTo("FF");
        assertThat(AnyBaseToAnyBase.base2base("0", 10, 2)).isEqualTo("0");
    }

    @Test
    void arbitraryBaseCommandLineRetriesInvalidInputs() throws Exception {
        var originalInput = System.in;
        var originalOutput = System.out;
        var capturedOutput = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream("10 1 102 2 1010 2 1 1010 x 1010 2 10".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(capturedOutput, true, StandardCharsets.UTF_8));
            AnyBaseToAnyBase.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertThat(capturedOutput.toString(StandardCharsets.UTF_8)).contains("Invalid base!", "The number is invalid for this base!", "Invalid input.")
            .endsWith("10" + System.lineSeparator());
    }

    @Test
    void anyBaseToDecimalConvertsAndRejectsUnsupportedDigits() {
        assertThat(AnyBaseToDecimal.convertToDecimal("101101", 2)).isEqualTo(45);
        assertThat(AnyBaseToDecimal.convertToDecimal("1A3", 16)).isEqualTo(419);
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("102", 2)).isInstanceOf(NumberFormatException.class);
        assertThatThrownBy(() -> AnyBaseToDecimal.convertToDecimal("ff", 16)).isInstanceOf(NumberFormatException.class);
    }

    @Test
    void restrictedBaseConversionHandlesZeroAndValidatesBaseRange() {
        assertThat(AnytoAny.convertBase(1011, 2, 8)).isEqualTo(13);
        assertThat(AnytoAny.convertBase(72, 8, 10)).isEqualTo(58);
        assertThat(AnytoAny.convertBase(0, 2, 10)).isZero();
        assertThrows(IllegalArgumentException.class, () -> AnytoAny.convertBase(10, 1, 2));
        assertThrows(IllegalArgumentException.class, () -> AnytoAny.convertBase(10, 11, 2));
        assertThrows(IllegalArgumentException.class, () -> AnytoAny.convertBase(10, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> AnytoAny.convertBase(10, 2, 11));
    }

    @ParameterizedTest
    @CsvSource({"'', ''", "f, Zg==", "fo, Zm8=", "foo, Zm9v", "foobar, Zm9vYmFy"})
    void base64MatchesKnownRfcVectors(String plainText, String encoded) {
        assertThat(Base64.encode(plainText)).isEqualTo(encoded);
        assertThat(Base64.decodeToString(encoded)).isEqualTo(plainText);
    }

    @Test
    void base64SupportsUtf8AndBinaryBytesAndRejectsMalformedInputs() {
        String text = "Grüße ☀";
        assertThat(Base64.decodeToString(Base64.encode(text))).isEqualTo(text);
        byte[] bytes = {(byte) 0xff, 0, 1};
        assertArrayEquals(bytes, Base64.decode(Base64.encode(bytes)));
        byte[] specialAlphabetBytes = {(byte) 0xfb, (byte) 0xff};
        assertThat(Base64.encode(specialAlphabetBytes)).isEqualTo("+/8=");
        assertArrayEquals(specialAlphabetBytes, Base64.decode("+/8="));
        assertArrayEquals(new byte[0], Base64.decode(""));
        assertThrows(IllegalArgumentException.class, () -> Base64.encode((byte[]) null));
        assertThrows(IllegalArgumentException.class, () -> Base64.encode((String) null));
        assertThrows(IllegalArgumentException.class, () -> Base64.decode(null));
        assertThrows(IllegalArgumentException.class, () -> Base64.decodeToString(null));
        assertThrows(IllegalArgumentException.class, () -> Base64.decode("abc"));
        assertThrows(IllegalArgumentException.class, () -> Base64.decode("AA?="));
        assertThrows(IllegalArgumentException.class, () -> Base64.decode("=AAA"));
        assertThrows(IllegalArgumentException.class, () -> Base64.decode("AA=A"));
    }

    @Test
    void binaryToDecimalHandlesNumericAndSignedStringInputs() {
        assertThat(BinaryToDecimal.binaryToDecimal(110101)).isEqualTo(53);
        assertThat(BinaryToDecimal.binaryToDecimal(0)).isZero();
        assertThat(BinaryToDecimal.binaryStringToDecimal("101101")).isEqualTo(45);
        assertThat(BinaryToDecimal.binaryStringToDecimal("-101")).isEqualTo(-5);
        assertThrows(IllegalArgumentException.class, () -> BinaryToDecimal.binaryToDecimal(102));
        assertThrows(IllegalArgumentException.class, () -> BinaryToDecimal.binaryStringToDecimal("10a"));
    }

    @Test
    void binaryToHexadecimalConvertsGroupsAndRejectsNonBinaryDigits() {
        assertThat(BinaryToHexadecimal.binToHex(0)).isEqualTo("0");
        assertThat(BinaryToHexadecimal.binToHex(110101111)).isEqualTo("1AF");
        assertThat(BinaryToHexadecimal.binToHex(1010)).isEqualTo("A");
        assertThrows(IllegalArgumentException.class, () -> BinaryToHexadecimal.binToHex(102));
    }

    @Test
    void binaryToOctalConvertsAndChecksTheDigits() {
        assertThat(BinaryToOctal.convertBinaryToOctal(0)).isEqualTo("0");
        assertThat(BinaryToOctal.convertBinaryToOctal(110101)).isEqualTo("65");
        assertThat(BinaryToOctal.convertBinaryToOctal(101010)).isEqualTo("52");
        assertThrows(IllegalArgumentException.class, () -> BinaryToOctal.convertBinaryToOctal(102));
    }

    @ParameterizedTest
    @CsvSource({"0,2,0", "13,2,1101", "255,16,FF", "35,36,Z"})
    void decimalToAnyBaseUsesExpectedDigits(int decimal, int base, String expected) {
        assertThat(DecimalToAnyBase.convertToAnyBase(decimal, base)).isEqualTo(expected);
    }

    @Test
    void decimalToAnyBaseEnforcesSupportedRadixBounds() {
        assertThrows(IllegalArgumentException.class, () -> DecimalToAnyBase.convertToAnyBase(10, 1));
        assertThrows(IllegalArgumentException.class, () -> DecimalToAnyBase.convertToAnyBase(10, 37));
    }

    @Test
    void decimalToBinaryImplementationsAgreeOnRepresentativeValues() {
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(0)).isZero();
        assertThat(DecimalToBinary.convertUsingConventionalAlgorithm(13)).isEqualTo(1101);
        assertThat(DecimalToBinary.convertUsingBitwiseAlgorithm(42)).isEqualTo(101010);
    }

    @Test
    void decimalToHexadecimalUsesLowercaseAndHandlesSignedIntegers() {
        assertThat(DecimalToHexadecimal.decToHex(0)).isEqualTo("0");
        assertThat(DecimalToHexadecimal.decToHex(48879)).isEqualTo("beef");
        assertThat(DecimalToHexadecimal.decToHex(-1)).isEqualTo("ffffffff");
    }

    @Test
    void decimalToOctalConvertsZeroAndRejectsNegativeValues() {
        assertThat(DecimalToOctal.convertToOctal(0)).isZero();
        assertThat(DecimalToOctal.convertToOctal(83)).isEqualTo(123);
        assertThrows(IllegalArgumentException.class, () -> DecimalToOctal.convertToOctal(-1));
    }

    @Test
    void endianConversionsReverseEachByteAndAreSymmetric() {
        assertThat(EndianConverter.bigToLittleEndian(0x12345678)).isEqualTo(0x78563412);
        assertThat(EndianConverter.littleToBigEndian(0x78563412)).isEqualTo(0x12345678);
        assertThat(EndianConverter.bigToLittleEndian(EndianConverter.bigToLittleEndian(0x12345678))).isEqualTo(0x12345678);
    }

    @Test
    void hexadecimalToBinaryPadsToAtLeastOneByte() {
        HexaDecimalToBinary converter = new HexaDecimalToBinary();
        assertThat(converter.convert("A1")).isEqualTo("10100001");
        assertThat(converter.convert("1")).isEqualTo("00000001");
        assertThat(converter.convert("100")).isEqualTo("100000000");
        assertThat(converter.completeDigits("101")).isEqualTo("00000101");
        assertThrows(NumberFormatException.class, () -> converter.convert("not-hex"));
    }

    @Tag("suspected-bug")
    @Test
    void hexadecimalToBinaryAcceptsUnsignedThirtyTwoBitValues() {
        assertThat(new HexaDecimalToBinary().convert("FFFFFFFF")).isEqualTo("11111111111111111111111111111111");
    }

    @Test
    void hexadecimalToDecimalHandlesCaseAndRejectsInvalidCharacters() {
        assertThat(HexaDecimalToDecimal.getHexaToDec("A1")).isEqualTo(161);
        assertThat(HexaDecimalToDecimal.getHexaToDec("ff")).isEqualTo(255);
        assertThat(HexaDecimalToDecimal.getHexaToDec("")).isZero();
        assertThrows(IllegalArgumentException.class, () -> HexaDecimalToDecimal.getHexaToDec("G"));
    }

    @Test
    void hexadecimalToOctalComposesBothConversions() {
        assertThat(HexToOct.hexToDecimal("1a")).isEqualTo(26);
        assertThat(HexToOct.decimalToOctal(26)).isEqualTo(32);
        assertThat(HexToOct.hexToOctal("1A")).isEqualTo(32);
        assertThat(HexToOct.hexToOctal("0")).isZero();
    }

    @Test
    void octalToBinaryPreservesThreeBitDigitGroups() {
        assertThat(OctalToBinary.convertOctalToBinary(0)).isZero();
        assertThat(OctalToBinary.convertOctalToBinary(52)).isEqualTo(101010);
        assertThat(OctalToBinary.convertOctalDigitToBinary(7)).isEqualTo(111);
        assertThat(OctalToBinary.convertOctalDigitToBinary(0)).isZero();
    }

    @Test
    void octalToDecimalValidatesTextInput() {
        assertThat(OctalToDecimal.convertOctalToDecimal("175")).isEqualTo(125);
        assertThat(OctalToDecimal.convertOctalToDecimal("0")).isZero();
        assertThrows(IllegalArgumentException.class, () -> OctalToDecimal.convertOctalToDecimal(""));
        assertThrows(IllegalArgumentException.class, () -> OctalToDecimal.convertOctalToDecimal(null));
        assertThrows(IllegalArgumentException.class, () -> OctalToDecimal.convertOctalToDecimal("128"));
    }

    @Test
    void octalToHexadecimalConvertsTextAndDecimalValues() {
        assertThat(OctalToHexadecimal.octalToDecimal("17")).isEqualTo(15);
        assertThat(OctalToHexadecimal.decimalToHexadecimal(255)).isEqualTo("FF");
        assertThat(OctalToHexadecimal.decimalToHexadecimal(0)).isEqualTo("0");
        assertThrows(IllegalArgumentException.class, () -> OctalToHexadecimal.octalToDecimal("8"));
        assertThrows(IllegalArgumentException.class, () -> OctalToHexadecimal.octalToDecimal(""));
    }
}

package com.thealgorithms.conversions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TextConversionsBehaviorTest {

    @Test
    void integerToEnglishNamesZeroAndGroupsAcrossThousands() {
        assertThat(IntegerToEnglish.integerToEnglishWords(0)).isEqualTo("Zero");
        assertThat(IntegerToEnglish.integerToEnglishWords(42)).isEqualTo("Forty Two");
        assertThat(IntegerToEnglish.integerToEnglishWords(20)).isEqualTo("Twenty");
        assertThat(IntegerToEnglish.integerToEnglishWords(21)).isEqualTo("Twenty One");
        assertThat(IntegerToEnglish.integerToEnglishWords(100)).isEqualTo("One Hundred");
        assertThat(IntegerToEnglish.integerToEnglishWords(101)).isEqualTo("One Hundred One");
        assertThat(IntegerToEnglish.integerToEnglishWords(999)).isEqualTo("Nine Hundred Ninety Nine");
        assertThat(IntegerToEnglish.integerToEnglishWords(1001)).isEqualTo("One Thousand One");
        assertThat(IntegerToEnglish.integerToEnglishWords(1_234_567)).isEqualTo("One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven");
        assertThat(IntegerToEnglish.integerToEnglishWords(Integer.MAX_VALUE)).isEqualTo("Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven");
    }

    @Test
    void integerToRomanUsesSubtractiveFormsAndHandlesNonPositiveInputs() {
        assertThat(IntegerToRoman.integerToRoman(1)).isEqualTo("I");
        assertThat(IntegerToRoman.integerToRoman(944)).isEqualTo("CMXLIV");
        assertThat(IntegerToRoman.integerToRoman(3999)).isEqualTo("MMMCMXCIX");
        assertThat(IntegerToRoman.integerToRoman(0)).isEmpty();
        assertThat(IntegerToRoman.integerToRoman(-5)).isEmpty();
    }

    @Test
    void romanToIntegerAcceptsLowercaseAndSubtractsSmallerPrecedingSymbols() {
        assertThat(RomanToInteger.romanToInt("MCMXCIV")).isEqualTo(1994);
        assertThat(RomanToInteger.romanToInt("xiv")).isEqualTo(14);
        assertThat(RomanToInteger.romanToInt("VIII")).isEqualTo(8);
        assertThat(RomanToInteger.romanToInt("")).isZero();
        assertThrows(IllegalArgumentException.class, () -> RomanToInteger.romanToInt("AB"));
        assertThrows(NullPointerException.class, () -> RomanToInteger.romanToInt(null));
    }

    @Test
    void numberToWordsHandlesWholeDecimalAndNegativeValues() {
        assertThat(NumberToWords.convert(new BigDecimal("0"))).isEqualTo("Zero");
        assertThat(NumberToWords.convert(new BigDecimal("1234567"))).isEqualTo("One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven");
        assertThat(NumberToWords.convert(new BigDecimal("-42.05"))).isEqualTo("Negative Forty Two Point Zero Five");
        assertThat(NumberToWords.convert(new BigDecimal("100.2"))).isEqualTo("One Hundred Point Two");
        assertThat(NumberToWords.convert(null)).isEqualTo("Invalid Input");
    }

    @ParameterizedTest
    @CsvSource({
        "19, Nineteen",
        "20, Twenty",
        "21, Twenty One",
        "99, Ninety Nine",
        "100, One Hundred",
        "101, One Hundred One",
        "999, Nine Hundred Ninety Nine",
        "1000001, One Million One"
    })
    void numberToWordsHandlesChunkAndHundredsBoundaries(String number, String expected) {
        assertThat(NumberToWords.convert(new BigDecimal(number))).isEqualTo(expected);
    }

    @Test
    void wordsToNumberParsesScaleConjunctionDecimalAndNegativeForms() {
        assertThat(WordsToNumber.convertToBigDecimal("one hundred and twenty-three")).isEqualByComparingTo("123");
        assertThat(WordsToNumber.convertToBigDecimal("one hundred and five")).isEqualByComparingTo("105");
        assertThat(WordsToNumber.convertToBigDecimal("one thousand and one")).isEqualByComparingTo("1001");
        assertThat(WordsToNumber.convertToBigDecimal("two million three thousand four")).isEqualByComparingTo("2003004");
        assertThat(WordsToNumber.convertToBigDecimal("negative forty-two point zero five")).isEqualByComparingTo("-42.05");
        assertThat(WordsToNumber.convertToBigDecimal("zero point five")).isEqualByComparingTo("0.5");
        assertThat(WordsToNumber.convert("zero")).isEqualTo("0");
    }

    @Test
    void wordsToNumberAllowsConjunctionBeforeDecimalPoint() {
        assertThat(WordsToNumber.convertToBigDecimal("one hundred and one point five"))
            .isEqualByComparingTo("101.5");
    }

    @Test
    void wordsToNumberReportsMalformedInputCategories() {
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert(null)).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.NULL_INPUT);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("   ")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.NULL_INPUT);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one gazillion")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNKNOWN_WORD);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one point")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.MISSING_DECIMAL_NUMBERS);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one point two hundred")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNEXPECTED_WORD_AFTER_POINT);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one and two")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.INVALID_CONJUNCTION);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("negative negative one")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.MULTIPLE_NEGATIVES);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one negative")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.INVALID_NEGATIVE);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one one")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNEXPECTED_WORD);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one hundred hundred")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNEXPECTED_WORD);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one thousand hundred")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNEXPECTED_WORD);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one thousand thousand")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNEXPECTED_WORD);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one million two billion")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.UNEXPECTED_WORD);
        assertThat(assertThrows(WordsToNumberException.class, () -> WordsToNumber.convert("one hundred and")).getErrorType())
            .isEqualTo(WordsToNumberException.ErrorType.INVALID_CONJUNCTION);
    }

    @Test
    void morseConversionSeparatesWordsAndMarksUnknownCodes() {
        assertThat(MorseCodeConverter.textToMorse("SOS HELP")).isEqualTo("... --- ... | .... . .-.. .--.");
        assertThat(MorseCodeConverter.morseToText("... --- ... | .... . .-.. .--.")).isEqualTo("SOS HELP");
        assertThat(MorseCodeConverter.textToMorse("Hi!")).isEqualTo(".... ..");
        assertThat(MorseCodeConverter.morseToText("... ..-.-")).isEqualTo("S?");
        assertThat(MorseCodeConverter.textToMorse("")).isEmpty();
    }

    @Test
    void phoneticAlphabetConvertsLettersDigitsAndPreservesPunctuation() {
        assertThat(PhoneticAlphabetConverter.textToPhonetic("A1b 2")).isEqualTo("Alpha One Bravo Two");
        assertThat(PhoneticAlphabetConverter.textToPhonetic("x-y")).isEqualTo("X-ray - Yankee");
        assertThat(PhoneticAlphabetConverter.textToPhonetic("")).isEmpty();
    }

    @Test
    void turkishCharactersAreReplacedAndOtherTextIsPreserved() {
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("ıİüÜöÖşŞçÇğĞ"))
            .isEqualTo("iIuUoOsScCgG");
        assertThat(TurkishToLatinConversion.convertTurkishToLatin("Merhaba!"))
            .isEqualTo("Merhaba!");
    }
}

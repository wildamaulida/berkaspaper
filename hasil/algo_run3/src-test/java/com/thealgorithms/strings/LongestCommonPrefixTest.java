package com.thealgorithms.strings;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LongestCommonPrefixTest {

    @ParameterizedTest
    @MethodSource("prefixCases")
    void shouldReturnLongestCommonPrefix(String[] input, String expected) {
        // Arrange

        // Act
        String actual = LongestCommonPrefix.longestCommonPrefix(input);

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    private static Stream<Arguments> prefixCases() {
        return Stream.of(
            Arguments.of(new String[] {"flower", "flow", "flight"}, "fl"),
            Arguments.of(new String[] {"single"}, "single"),
            Arguments.of(new String[] {"", "anything"}, ""),
            Arguments.of(new String[] {"same", "same", "same"}, "same"),
            Arguments.of(new String[] {"dog", "racecar", "car"}, ""),
            Arguments.of(new String[0], ""),
            Arguments.of(null, "")
        );
    }
}

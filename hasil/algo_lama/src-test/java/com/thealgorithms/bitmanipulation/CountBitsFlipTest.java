package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.InvocationTargetException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class CountBitsFlipTest {
    @ParameterizedTest
    @ValueSource(longs = {0, 1, 2, 3, -1, -2, 4095, Long.MIN_VALUE, Long.MAX_VALUE})
    void bothImplementationsMatchJdkBitCount(long value) {
        long target = Long.rotateLeft(value, 13) ^ 0x5A5A5A5A5A5A5A5AL;
        long expected = Long.bitCount(value ^ target);
        assertThat(CountBitsFlip.countBitsFlip(value, target)).isEqualTo(expected);
        assertThat(CountBitsFlip.countBitsFlipAlternative(value, target)).isEqualTo(expected);
    }

    @Test
    void exhaustivelyDifferentiatesSmallLongInputsAgainstJdk() {
        for (long value = 0; value <= 4095; value++) {
            long target = value ^ 0x5555L;
            long expected = Long.bitCount(value ^ target);
            assertThat(CountBitsFlip.countBitsFlip(value, target)).isEqualTo(expected);
            assertThat(CountBitsFlip.countBitsFlipAlternative(value, target)).isEqualTo(expected);
        }
    }

    @Test
    void utilityConstructorRejectsInstantiation() {
        assertThatThrownBy(() -> {
            var constructor = CountBitsFlip.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        }).isInstanceOf(InvocationTargetException.class)
            .hasRootCauseInstanceOf(AssertionError.class)
            .hasRootCauseMessage("No instances.");
    }
}

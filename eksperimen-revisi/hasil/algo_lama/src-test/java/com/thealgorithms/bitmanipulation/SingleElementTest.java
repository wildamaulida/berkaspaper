package com.thealgorithms.bitmanipulation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.InvocationTargetException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

final class SingleElementTest {
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 4095, -1, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void xorReturnsTheUniqueArrayElement(int unique) {
        assertThat(SingleElement.findSingleElement(new int[] {unique, 7, -8, 7, -8})).isEqualTo(unique);
    }

    @Test
    void checksSmallUniqueValuesAndEmptyInput() {
        assertThat(SingleElement.findSingleElement(new int[0])).isZero();
        for (int unique = 0; unique <= 4095; unique++) {
            assertThat(SingleElement.findSingleElement(new int[] {unique, 127, 127})).isEqualTo(unique);
        }
    }

    @Test
    void rejectsNullArray() {
        assertThatThrownBy(() -> SingleElement.findSingleElement(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void utilityConstructorRejectsInstantiation() {
        assertThatThrownBy(() -> {
            var constructor = SingleElement.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        }).isInstanceOf(InvocationTargetException.class)
            .hasRootCauseInstanceOf(UnsupportedOperationException.class)
            .hasRootCauseMessage("Utility Class");
    }
}

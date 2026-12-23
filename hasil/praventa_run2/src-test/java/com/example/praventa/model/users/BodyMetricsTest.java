package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BodyMetricsTest {

    @Test
    void shouldDefaultWeightAndHeightToZero() {
        // Arrange & Act
        BodyMetrics metrics = new BodyMetrics();

        // Assert
        assertEquals(0, metrics.getWeight());
        assertEquals(0, metrics.getHeight());
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE})
    void shouldStoreWeightAndHeightValues(int value) {
        // Arrange
        BodyMetrics metrics = new BodyMetrics();

        // Act
        metrics.setWeight(value);
        metrics.setHeight(value);

        // Assert
        assertEquals(value, metrics.getWeight());
        assertEquals(value, metrics.getHeight());
    }
}

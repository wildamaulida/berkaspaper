package com.example.praventa.model.users;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class BodyMetricsTest {

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE})
    void shouldPreserveWeightAndHeightAtIntegerBoundaries(int value) {
        // Arrange
        BodyMetrics metrics = new BodyMetrics();

        // Act
        metrics.setWeight(value);
        metrics.setHeight(value);

        // Assert
        assertThat(metrics.getWeight()).isEqualTo(value);
        assertThat(metrics.getHeight()).isEqualTo(value);
    }

    @org.junit.jupiter.api.Test
    void shouldStartWithZeroWeightAndHeight() {
        // Arrange & Act
        BodyMetrics metrics = new BodyMetrics();

        // Assert
        assertThat(metrics.getWeight()).isZero();
        assertThat(metrics.getHeight()).isZero();
    }
}

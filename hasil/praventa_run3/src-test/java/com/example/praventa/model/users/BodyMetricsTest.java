package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class BodyMetricsTest {

    @Test
    void shouldDefaultWeightAndHeightToZero() {
        BodyMetrics metrics = new BodyMetrics();

        assertThat(metrics.getWeight()).isZero();
        assertThat(metrics.getHeight()).isZero();
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE})
    void shouldPreserveWeightAndHeightValues(int value) {
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(value);
        metrics.setHeight(value);

        assertThat(metrics.getWeight()).isEqualTo(value);
        assertThat(metrics.getHeight()).isEqualTo(value);
    }
}

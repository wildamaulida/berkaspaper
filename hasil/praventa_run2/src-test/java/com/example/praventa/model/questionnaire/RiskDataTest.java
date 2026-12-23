package com.example.praventa.model.questionnaire;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class RiskDataTest {

    @Test
    void shouldExposeValuesProvidedToConstructor() {
        // Arrange
        RiskData risk = new RiskData("diabetes", 0.35, "#123456");

        // Act & Assert
        assertAll(
                () -> assertEquals("diabetes", risk.getName()),
                () -> assertEquals(0.35, risk.getPercentage()),
                () -> assertEquals("#123456", risk.getColor())
        );
    }

    @Test
    void shouldDefaultPercentageToZeroAndTextFieldsToNull() {
        // Arrange & Act
        RiskData risk = new RiskData();

        // Assert
        assertNull(risk.getName());
        assertEquals(0.0, risk.getPercentage(), 0.0);
        assertNull(risk.getColor());
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.MIN_VALUE, -1.0, 0.0, 0.5, Double.MAX_VALUE})
    void shouldPreservePercentageAcrossNumericBoundaries(double percentage) {
        // Arrange & Act
        RiskData risk = new RiskData("risk", percentage, "color");

        // Assert
        assertEquals(percentage, risk.getPercentage(), 0.0);
    }
}

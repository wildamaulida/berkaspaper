package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class PersonalDataTest {

    @Test
    void shouldUsePlaceholderValuesAndDefaultMetrics() {
        // Arrange & Act
        PersonalData personalData = new PersonalData();

        // Assert
        assertAll(
                () -> assertEquals("__", personalData.getGender()),
                () -> assertEquals("__", personalData.getAge()),
                () -> assertEquals(0, personalData.getBodyMetrics().getWeight()),
                () -> assertEquals(0, personalData.getBodyMetrics().getHeight())
        );
    }

    @Test
    void shouldStorePersonalDataFields() {
        // Arrange
        PersonalData personalData = new PersonalData();
        BodyMetrics metrics = new BodyMetrics();

        // Act
        personalData.setGender("female");
        personalData.setAge("42");
        personalData.setBodyMetrics(metrics);

        // Assert
        assertAll(
                () -> assertEquals("female", personalData.getGender()),
                () -> assertEquals("42", personalData.getAge()),
                () -> assertSame(metrics, personalData.getBodyMetrics())
        );
    }
}

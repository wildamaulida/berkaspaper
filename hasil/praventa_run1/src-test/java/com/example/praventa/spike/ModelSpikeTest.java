package com.example.praventa.spike;

import com.example.praventa.model.users.PersonalData;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ModelSpikeTest {

    @Test
    void shouldExposeDefaultsAndKeepAssignedValues() {
        // Arrange
        PersonalData personalData = new PersonalData();

        // Act
        personalData.setGender("Perempuan");
        personalData.setAge("35");

        // Assert
        assertThat(personalData.getGender()).isEqualTo("Perempuan");
        assertThat(personalData.getAge()).isEqualTo("35");
        assertThat(personalData.getBodyMetrics().getWeight()).isZero();
        assertThat(personalData.getBodyMetrics().getHeight()).isZero();
    }
}

package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PersonalDataTest {

    @Test
    void shouldProvideDefaultsAndRetainAssignedNestedData() {
        // Arrange
        PersonalData personalData = new PersonalData();
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(63);
        metrics.setHeight(168);

        // Act
        personalData.setGender("Perempuan");
        personalData.setAge("35");
        personalData.setBodyMetrics(metrics);

        // Assert
        assertThat(personalData.getGender()).isEqualTo("Perempuan");
        assertThat(personalData.getAge()).isEqualTo("35");
        assertThat(personalData.getBodyMetrics()).isSameAs(metrics);
        assertThat(personalData.getBodyMetrics().getWeight()).isEqualTo(63);
        assertThat(personalData.getBodyMetrics().getHeight()).isEqualTo(168);
    }

    @Test
    void shouldDefaultGenderAndAgeToPlaceholderWithZeroMetrics() {
        // Arrange & Act
        PersonalData personalData = new PersonalData();

        // Assert
        assertThat(personalData.getGender()).isEqualTo("__");
        assertThat(personalData.getAge()).isEqualTo("__");
        assertThat(personalData.getBodyMetrics()).isNotNull();
        assertThat(personalData.getBodyMetrics().getWeight()).isZero();
        assertThat(personalData.getBodyMetrics().getHeight()).isZero();
    }
}

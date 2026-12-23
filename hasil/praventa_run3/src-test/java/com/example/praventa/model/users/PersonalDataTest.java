package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PersonalDataTest {

    @Test
    void shouldUsePlaceholderValuesAndDefaultMetrics() {
        PersonalData personalData = new PersonalData();

        assertThat(personalData.getGender()).isEqualTo("__");
        assertThat(personalData.getAge()).isEqualTo("__");
        assertThat(personalData.getBodyMetrics()).isNotNull();
        assertThat(personalData.getBodyMetrics().getWeight()).isZero();
        assertThat(personalData.getBodyMetrics().getHeight()).isZero();
    }

    @Test
    void shouldExposeAssignedValuesAndNestedMetrics() {
        PersonalData personalData = new PersonalData();
        BodyMetrics metrics = new BodyMetrics();
        metrics.setWeight(68);
        metrics.setHeight(172);
        personalData.setGender("Perempuan");
        personalData.setAge("30");
        personalData.setBodyMetrics(metrics);

        assertThat(personalData.getGender()).isEqualTo("Perempuan");
        assertThat(personalData.getAge()).isEqualTo("30");
        assertThat(personalData.getBodyMetrics()).isSameAs(metrics);
    }
}

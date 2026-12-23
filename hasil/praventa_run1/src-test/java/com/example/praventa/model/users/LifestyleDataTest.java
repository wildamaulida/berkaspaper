package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LifestyleDataTest {

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE})
    void shouldPreserveNumericLifestyleValues(int value) {
        // Arrange
        LifestyleData lifestyle = new LifestyleData();

        // Act
        lifestyle.setFastFoodFrequency(value);
        lifestyle.setStressLevel(value);

        // Assert
        assertThat(lifestyle.getFastFoodFrequency()).isEqualTo(value);
        assertThat(lifestyle.getStressLevel()).isEqualTo(value);
    }

    @Test
    void shouldRoundTripTextFieldsAndSleepHabits() {
        // Arrange
        LifestyleData lifestyle = new LifestyleData();
        List<String> habits = List.of("Tidur awal", "Tidak tidur siang");

        // Act
        lifestyle.setDrinkType("Air putih");
        lifestyle.setSmokingHabit("Tidak");
        lifestyle.setAlcoholHabit("Tidak");
        lifestyle.setPhysicalActivity("Berjalan kaki");
        lifestyle.setMainStressCause("Pekerjaan");
        lifestyle.setSleepHabits(habits);

        // Assert
        assertThat(lifestyle.getDrinkType()).isEqualTo("Air putih");
        assertThat(lifestyle.getSmokingHabit()).isEqualTo("Tidak");
        assertThat(lifestyle.getAlcoholHabit()).isEqualTo("Tidak");
        assertThat(lifestyle.getPhysicalActivity()).isEqualTo("Berjalan kaki");
        assertThat(lifestyle.getMainStressCause()).isEqualTo("Pekerjaan");
        assertThat(lifestyle.getSleepHabits()).containsExactly("Tidur awal", "Tidak tidur siang");
    }

    @Test
    void shouldInitializeSleepHabitsAsEmptyList() {
        // Arrange & Act
        LifestyleData lifestyle = new LifestyleData();

        // Assert
        assertThat(lifestyle.getSleepHabits()).isEmpty();
    }
}

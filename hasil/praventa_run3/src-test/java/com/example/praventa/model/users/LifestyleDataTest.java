package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LifestyleDataTest {

    @Test
    void shouldInitializeSleepHabitsAsEmptyList() {
        LifestyleData lifestyle = new LifestyleData();

        assertThat(lifestyle.getSleepHabits()).isEmpty();
    }

    @Test
    void shouldExposeAllAssignedLifestyleValues() {
        LifestyleData lifestyle = new LifestyleData();
        List<String> sleepHabits = List.of("Tidur teratur", "Mendengkur");
        lifestyle.setFastFoodFrequency(3);
        lifestyle.setDrinkType("Air putih");
        lifestyle.setSmokingHabit("Tidak");
        lifestyle.setAlcoholHabit("Tidak");
        lifestyle.setPhysicalActivity("Berjalan");
        lifestyle.setSleepHabits(sleepHabits);
        lifestyle.setStressLevel(2);
        lifestyle.setMainStressCause("Pekerjaan");

        assertThat(lifestyle.getFastFoodFrequency()).isEqualTo(3);
        assertThat(lifestyle.getDrinkType()).isEqualTo("Air putih");
        assertThat(lifestyle.getSmokingHabit()).isEqualTo("Tidak");
        assertThat(lifestyle.getAlcoholHabit()).isEqualTo("Tidak");
        assertThat(lifestyle.getPhysicalActivity()).isEqualTo("Berjalan");
        assertThat(lifestyle.getSleepHabits()).isSameAs(sleepHabits);
        assertThat(lifestyle.getStressLevel()).isEqualTo(2);
        assertThat(lifestyle.getMainStressCause()).isEqualTo("Pekerjaan");
    }
}

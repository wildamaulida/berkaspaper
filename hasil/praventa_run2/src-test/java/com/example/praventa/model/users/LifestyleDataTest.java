package com.example.praventa.model.users;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class LifestyleDataTest {

    @Test
    void shouldInitializeSleepHabitsToAnEmptyList() {
        // Arrange & Act
        LifestyleData lifestyle = new LifestyleData();

        // Assert
        assertEquals(List.of(), lifestyle.getSleepHabits());
    }

    @Test
    void shouldStoreAllLifestyleFields() {
        // Arrange
        LifestyleData lifestyle = new LifestyleData();
        List<String> sleepHabits = List.of("late bedtime", "short sleep");

        // Act
        lifestyle.setFastFoodFrequency(3);
        lifestyle.setDrinkType("water");
        lifestyle.setSmokingHabit("never");
        lifestyle.setAlcoholHabit("never");
        lifestyle.setPhysicalActivity("walking");
        lifestyle.setSleepHabits(sleepHabits);
        lifestyle.setStressLevel(4);
        lifestyle.setMainStressCause("work");

        // Assert
        assertAll(
                () -> assertEquals(3, lifestyle.getFastFoodFrequency()),
                () -> assertEquals("water", lifestyle.getDrinkType()),
                () -> assertEquals("never", lifestyle.getSmokingHabit()),
                () -> assertEquals("never", lifestyle.getAlcoholHabit()),
                () -> assertEquals("walking", lifestyle.getPhysicalActivity()),
                () -> assertSame(sleepHabits, lifestyle.getSleepHabits()),
                () -> assertEquals(4, lifestyle.getStressLevel()),
                () -> assertEquals("work", lifestyle.getMainStressCause())
        );
    }
}

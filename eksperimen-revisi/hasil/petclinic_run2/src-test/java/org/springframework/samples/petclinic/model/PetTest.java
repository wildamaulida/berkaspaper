package org.springframework.samples.petclinic.model;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PetTest {

    @Test
    void shouldOrderVisitsNewestFirstAndMaintainPetBackReference() {
        // Arrange
        Pet pet = new Pet();
        Visit older = new Visit();
        older.setDate(LocalDate.of(2020, 1, 1));
        Visit newer = new Visit();
        newer.setDate(LocalDate.of(2022, 1, 1));

        // Act
        pet.addVisit(older);
        pet.addVisit(newer);
        List<Visit> visits = pet.getVisits();

        // Assert
        assertEquals(List.of(newer, older), visits);
        assertSame(pet, older.getPet());
        assertSame(pet, newer.getPet());
        assertThrows(UnsupportedOperationException.class, () -> visits.add(new Visit()));
    }

    @Test
    void shouldOrderVisitsAfterReplacingTheCollection() {
        // Arrange
        Pet pet = new Pet();
        Visit older = new Visit();
        older.setDate(LocalDate.of(2020, 1, 1));
        Visit newer = new Visit();
        newer.setDate(LocalDate.of(2022, 1, 1));

        // Act
        pet.setVisits(List.of(older, newer));

        // Assert
        assertEquals(List.of(newer, older), pet.getVisits());
    }
}

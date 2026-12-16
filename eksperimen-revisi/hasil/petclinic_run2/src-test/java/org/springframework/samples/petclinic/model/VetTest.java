package org.springframework.samples.petclinic.model;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VetTest {

    @Test
    void shouldSortSpecialtiesCountThemAndClearThem() {
        // Arrange
        Vet vet = new Vet();
        Specialty surgery = new Specialty();
        surgery.setName("Surgery");
        Specialty cardiology = new Specialty();
        cardiology.setName("cardiology");

        // Act
        vet.addSpecialty(surgery);
        vet.addSpecialty(cardiology);

        // Assert
        assertEquals(2, vet.getNrOfSpecialties());
        List<Specialty> specialties = vet.getSpecialties();
        assertEquals(List.of(cardiology, surgery), specialties);
        assertThrows(UnsupportedOperationException.class, () -> specialties.clear());
        vet.clearSpecialties();
        assertEquals(0, vet.getNrOfSpecialties());
    }
}

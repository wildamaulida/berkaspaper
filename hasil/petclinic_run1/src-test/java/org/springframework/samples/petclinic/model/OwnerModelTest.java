package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class OwnerModelTest {

    @Test
    void shouldFindPetWithoutCaseSensitivity() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("Milo");
        owner.addPet(pet);

        // Act
        Pet found = owner.getPet("mIlO");

        // Assert
        assertSame(pet, found);
    }
}

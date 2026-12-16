package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OwnerTest {

    @Test
    void shouldFindPetIgnoringCase() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("Milo");
        owner.addPet(pet);

        // Act
        Pet result = owner.getPet("mIlO");

        // Assert
        assertSame(pet, result);
    }

    @Test
    void shouldIgnoreNewPetWhenRequestedAndReturnNullWhenNoPersistedMatchExists() {
        // Arrange
        Owner owner = new Owner();
        Pet newPet = new Pet();
        newPet.setName("Milo");
        owner.addPet(newPet);
        Pet persistedPet = new Pet();
        persistedPet.setId(4);
        persistedPet.setName("Milo");
        owner.addPet(persistedPet);

        // Act
        Pet result = owner.getPet("milo", true);
        Pet noMatch = owner.getPet("Other", true);

        // Assert
        assertSame(persistedPet, result);
        assertNull(noMatch);
    }

    @Test
    void shouldSortPetsByNameAndExposeAnImmutableList() {
        // Arrange
        Owner owner = new Owner();
        Pet zoe = new HashControlledPet("Zoe", 1);
        Pet anna = new HashControlledPet("Anna", 2);
        owner.setPets(List.of(zoe, anna));

        // Act
        List<Pet> pets = owner.getPets();

        // Assert
        assertEquals(List.of(anna, zoe), pets);
        assertThrows(UnsupportedOperationException.class, () -> pets.clear());
    }

    private static final class HashControlledPet extends Pet {

        private final int hash;

        private HashControlledPet(String name, int hash) {
            setName(name);
            this.hash = hash;
        }

        @Override
        public int hashCode() {
            return this.hash;
        }
    }

    @Test
    void shouldFindPetById() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setId(12);
        owner.addPet(pet);

        // Act
        Pet result = owner.getPet(12);

        // Assert
        assertSame(pet, result);
    }

    @Test
    void shouldIncludeOwnerFieldsInStringRepresentation() {
        // Arrange
        Owner owner = new Owner();
        owner.setId(5);
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        // Act
        String text = owner.toString();

        // Assert
        assertTrue(text.contains("lastName = 'Lovelace'"), text);
        assertTrue(text.contains("firstName = 'Ada'"));
        assertTrue(text.contains("address = '1 Analytical Engine Way'"));
        assertTrue(text.contains("city = 'London'"));
        assertTrue(text.contains("telephone = '1234567890'"));
    }
}

package org.springframework.samples.petclinic.repository.jdbc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.orm.ObjectRetrievalFailureException;

import javax.sql.DataSource;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JdbcPetRepositoryImplTest {

    private JdbcTemplate jdbcTemplate;
    private JdbcOwnerRepositoryImpl ownerRepository;
    private JdbcPetRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        DataSource dataSource = JdbcTestDatabase.create("jdbc_pet_repository_test");
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.ownerRepository = new JdbcOwnerRepositoryImpl(dataSource);
        this.repository = new JdbcPetRepositoryImpl(dataSource, this.ownerRepository);
    }

    @Test
    void shouldFindPetAndItsOwnerAndVisits() {
        // Arrange and Act
        Pet pet = this.repository.findById(7);

        // Assert
        assertEquals("Samantha", pet.getName());
        assertEquals("Coleman", pet.getOwner().getLastName());
        assertEquals(2, pet.getVisits().size());
        assertNotNull(pet.getType());
        assertThrows(ObjectRetrievalFailureException.class, () -> this.repository.findById(-1));
    }

    @Test
    void shouldSaveNewAndExistingPet() {
        // Arrange
        Pet pet = new Pet();
        pet.setName("Test pet");
        pet.setBirthDate(LocalDate.of(2020, 2, 29));
        pet.setType(type(1));
        pet.setOwner(this.ownerRepository.findById(1));

        // Act
        this.repository.save(pet);
        pet.setName("Renamed pet");
        this.repository.save(pet);

        // Assert
        assertEquals("Renamed pet", this.jdbcTemplate.queryForObject(
            "SELECT name FROM pets WHERE id = ?", String.class, pet.getId()));
    }

    @Test
    void shouldLoadAllPetsWithTheirTypeAndOwner() {
        // Arrange and Act
        var pets = this.repository.findAll();

        // Assert
        assertEquals(13, pets.size());
        assertNotNull(pets.iterator().next().getType());
        assertNotNull(pets.iterator().next().getOwner());
        assertEquals(6, this.repository.findPetTypes().size());
    }

    @Test
    void shouldDeletePetAndItsVisits() {
        // Arrange
        Pet pet = this.repository.findById(7);

        // Act
        this.repository.delete(pet);

        // Assert
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM pets WHERE id = ?", Integer.class, 7));
        assertEquals(0, this.jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id = ?", Integer.class, 7));
    }

    private PetType type(int id) {
        PetType type = new PetType();
        type.setId(id);
        return type;
    }
}

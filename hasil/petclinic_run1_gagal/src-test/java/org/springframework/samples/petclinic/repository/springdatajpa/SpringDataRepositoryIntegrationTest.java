package org.springframework.samples.petclinic.repository.springdatajpa;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.samples.petclinic.repository.UserRepository;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.samples.petclinic.repository.VisitRepository;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.jpa.show-sql=false",
    "spring.datasource.url=jdbc:h2:mem:petclinic-spring-data;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
@ActiveProfiles({"h2", "spring-data-jpa"})
@Transactional
class SpringDataRepositoryIntegrationTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private PetTypeRepository petTypeRepository;

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VetRepository vetRepository;

    @Autowired
    private VisitRepository visitRepository;

    @Test
    void shouldSearchAndPageOwnersAndLoadTheirPets() {
        // Arrange

        // Act
        Collection<Owner> matches = ownerRepository.findByLastName("Dav");
        Page<Owner> matchingPage = ownerRepository.findByLastName("Dav", PageRequest.of(0, 1));
        Page<Owner> page = ownerRepository.findAll(PageRequest.of(1, 3));
        Owner owner = ownerRepository.findById(6);

        // Assert
        assertEquals(2, matches.size());
        assertEquals(2, matchingPage.getTotalElements());
        assertEquals(1, matchingPage.getNumberOfElements());
        assertEquals(10, page.getTotalElements());
        assertEquals(3, page.getNumberOfElements());
        assertEquals(2, owner.getPets().size());
        assertNull(ownerRepository.findById(-1));
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Spring Data");
        owner.setLastName("Owner");
        owner.setAddress("1 Spring Data Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");

        // Act
        ownerRepository.save(owner);
        entityManager.flush();
        owner.setAddress("2 Spring Data Street");
        ownerRepository.save(owner);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertNotNull(owner.getId());
        assertEquals("2 Spring Data Street", ownerRepository.findById(owner.getId()).getAddress());
        assertEquals(11, ownerRepository.findAll().size());
    }

    @Test
    void shouldReadPetTypesAndPets() {
        // Arrange

        // Act
        List<PetType> petTypes = petRepository.findPetTypes();
        Collection<Pet> pets = petRepository.findAll();
        Pet pet = petRepository.findById(1);

        // Assert
        assertEquals(6, petTypes.size());
        assertEquals("bird", petTypes.get(0).getName());
        assertEquals(13, pets.size());
        assertEquals("Leo", pet.getName());
        assertNull(petRepository.findById(-1));
    }

    @Test
    void shouldInsertAndUpdatePet() {
        // Arrange
        Pet pet = new Pet();
        pet.setName("Spring Data pet");
        pet.setBirthDate(LocalDate.of(2022, 5, 6));
        pet.setOwner(ownerRepository.findById(1));
        pet.setType(petTypeRepository.findById(1));

        // Act
        petRepository.save(pet);
        entityManager.flush();
        pet.setName("Updated Spring Data pet");
        petRepository.save(pet);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals("Updated Spring Data pet", petRepository.findById(pet.getId()).getName());
    }

    @Test
    void shouldDeleteDetachedPetAndItsVisits() {
        // Arrange
        Pet pet = petRepository.findById(7);
        entityManager.clear();

        // Act
        petRepository.delete(pet);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE id=7", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id=7", Integer.class));
    }

    @Test
    void shouldDeleteManagedPetAndItsVisits() {
        // Arrange
        Pet pet = petRepository.findById(7);

        // Act
        petRepository.delete(pet);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE id=7", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id=7", Integer.class));
    }

    @Test
    void shouldFindAndUpdatePetType() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("spring-data-type");

        // Act
        petTypeRepository.save(petType);
        entityManager.flush();
        petType.setName("updated-spring-data-type");
        petTypeRepository.save(petType);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals("updated-spring-data-type", petTypeRepository.findById(petType.getId()).getName());
        assertEquals(petType.getId(), petTypeRepository.findByName("updated-spring-data-type").getId());
        assertTrue(petTypeRepository.findAll().size() >= 7);
        assertNull(petTypeRepository.findById(-1));
    }

    @Test
    void shouldDeleteUnusedPetType() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("spring-data-unused-type");
        petTypeRepository.save(petType);
        entityManager.flush();

        // Act
        petTypeRepository.delete(petType);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM types WHERE id=?", Integer.class, petType.getId()));
    }

    @Test
    void shouldDeleteDetachedUnusedPetType() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("spring-data-detached-unused-type");
        petTypeRepository.save(petType);
        entityManager.flush();
        entityManager.clear();

        // Act
        petTypeRepository.delete(petType);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM types WHERE id=?", Integer.class, petType.getId()));
    }

    @Test
    void shouldDeletePetTypeWithDependentPetsAndVisits() {
        // Arrange
        PetType petType = petTypeRepository.findById(1);

        // Act
        petTypeRepository.delete(petType);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM types WHERE id=1", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE type_id=1", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id IN (1, 7, 8, 13)", Integer.class));
    }

    @Test
    void shouldFindAndSaveSpecialties() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("spring-data-specialty");

        // Act
        specialtyRepository.save(specialty);
        entityManager.flush();
        specialty.setName("updated-spring-data-specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals(4, specialtyRepository.findAll().size());
        assertEquals(1, specialtyRepository.findSpecialtiesByNameIn(Set.of("radiology")).size());
        assertTrue(specialtyRepository.findSpecialtiesByNameIn(Set.of("missing")).isEmpty());
        assertEquals("updated-spring-data-specialty",
            specialtyRepository.findById(specialty.getId()).getName());
    }

    @Test
    void shouldDeleteDetachedSpecialty() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("spring-data-detached-specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        entityManager.clear();

        // Act
        specialtyRepository.delete(specialty);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM specialties WHERE id=?", Integer.class, specialty.getId()));
    }

    @Test
    void shouldDeleteManagedSpecialtyWithoutVetLinks() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("spring-data-managed-specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();

        // Act
        specialtyRepository.delete(specialty);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM specialties WHERE id=?", Integer.class, specialty.getId()));
    }

    @Test
    void shouldInsertAndUpdateUserRoles() {
        // Arrange
        User user = new User();
        user.setUsername("spring-data-user");
        user.setPassword("initial-password");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));

        // Act
        userRepository.save(user);
        entityManager.flush();
        User persistedUser = entityManager.find(User.class, "spring-data-user");
        persistedUser.setPassword("updated-password");
        userRepository.save(persistedUser);
        entityManager.flush();
        entityManager.clear();

        // Assert
        User saved = entityManager.find(User.class, "spring-data-user");
        assertEquals("updated-password", saved.getPassword());
        assertEquals("ROLE_TEST", saved.getRoles().iterator().next().getName());
    }

    @Test
    void shouldReadAndSaveVetWithSpecialties() {
        // Arrange
        Vet newVet = new Vet();
        newVet.setFirstName("Spring Data");
        newVet.setLastName("Vet");
        newVet.addSpecialty(specialtyRepository.findById(2));

        // Act
        Vet existingVet = vetRepository.findById(3);
        Collection<Vet> existingVets = vetRepository.findAll();
        vetRepository.save(newVet);
        entityManager.flush();
        newVet.setLastName("UpdatedSpringDataVet");
        vetRepository.save(newVet);
        entityManager.flush();

        // Assert
        assertEquals("Douglas", existingVet.getLastName());
        assertEquals(6, existingVets.size());
        assertEquals(1, newVet.getNrOfSpecialties());
        assertNotNull(newVet.getId());
    }

    @Test
    void shouldInsertUpdateAndReadVisits() {
        // Arrange
        Visit visit = new Visit();
        visit.setPet(petRepository.findById(7));
        visit.setDate(LocalDate.of(2023, 9, 10));
        visit.setDescription("Spring Data visit");

        // Act
        visitRepository.save(visit);
        entityManager.flush();
        visit.setDescription("Updated Spring Data visit");
        visitRepository.save(visit);
        entityManager.flush();
        entityManager.clear();
        Visit saved = visitRepository.findById(visit.getId());
        List<Visit> petVisits = visitRepository.findByPetId(7);
        Collection<Visit> allVisits = visitRepository.findAll();

        // Assert
        assertEquals("Updated Spring Data visit", saved.getDescription());
        assertEquals(3, petVisits.size());
        assertEquals(5, allVisits.size());
    }

    @Test
    void shouldDeleteDetachedVisit() {
        // Arrange
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();
        entityManager.clear();

        // Act
        visitRepository.delete(visit);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE id=?", Integer.class, visitId));
    }

    @Test
    void shouldDeleteManagedVisit() {
        // Arrange
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();

        // Act
        visitRepository.delete(visit);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE id=?", Integer.class, visitId));
    }
}

package org.springframework.samples.petclinic.repository.jpa;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Tag;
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
import org.springframework.dao.EmptyResultDataAccessException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.jpa.show-sql=false")
@ActiveProfiles({"h2", "jpa"})
@Transactional
class JpaRepositoryIntegrationTest {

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
        Owner owner = ownerRepository.findById(6);
        Collection<Owner> allOwners = ownerRepository.findAll();
        Page<Owner> allPage = ownerRepository.findAll(PageRequest.of(1, 3));

        // Assert
        assertEquals(2, matches.size());
        assertEquals(2, matchingPage.getTotalElements());
        assertEquals(1, matchingPage.getNumberOfElements());
        assertEquals("Coleman", owner.getLastName());
        assertEquals(2, owner.getPets().size());
        assertEquals(10, allOwners.size());
        assertEquals(10, allPage.getTotalElements());
        assertEquals(3, allPage.getNumberOfElements());
        assertThrows(EmptyResultDataAccessException.class, () -> ownerRepository.findById(-1));
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("JPA");
        owner.setLastName("Owner");
        owner.setAddress("1 JPA Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");

        // Act
        ownerRepository.save(owner);
        owner.setAddress("2 JPA Street");
        ownerRepository.save(owner);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertNotNull(owner.getId());
        assertEquals("2 JPA Street", ownerRepository.findById(owner.getId()).getAddress());
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteOwnerAndCascadeToPetsAndVisits() {
        // Arrange
        Owner owner = ownerRepository.findById(6);

        // Act
        ownerRepository.delete(owner);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM owners WHERE id=6", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE owner_id=6", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id IN (7, 8)", Integer.class));
    }

    @Test
    void shouldDeleteDetachedOwnerWithoutPets() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Detached");
        owner.setLastName("Owner");
        owner.setAddress("3 JPA Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");
        ownerRepository.save(owner);
        entityManager.flush();
        entityManager.clear();

        // Act
        ownerRepository.delete(owner);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM owners WHERE id=?", Integer.class, owner.getId()));
    }

    @Test
    void shouldFindPetTypesAndPets() {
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
        pet.setName("JPA pet");
        pet.setBirthDate(LocalDate.of(2021, 4, 5));
        pet.setOwner(ownerRepository.findById(1));
        pet.setType(petTypeRepository.findById(1));

        // Act
        petRepository.save(pet);
        entityManager.flush();
        pet.setName("Updated JPA pet");
        petRepository.save(pet);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals("Updated JPA pet", petRepository.findById(pet.getId()).getName());
    }

    @Test
    void shouldDeletePetAndItsVisits() {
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
        petType.setName("jpa-test-type");

        // Act
        petTypeRepository.save(petType);
        entityManager.flush();
        petType.setName("updated-jpa-test-type");
        petTypeRepository.save(petType);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals("updated-jpa-test-type", petTypeRepository.findById(petType.getId()).getName());
        assertEquals(petType.getId(), petTypeRepository.findByName("updated-jpa-test-type").getId());
        assertTrue(petTypeRepository.findAll().size() >= 7);
        assertNull(petTypeRepository.findById(-1));
        assertThrows(EmptyResultDataAccessException.class, () -> petTypeRepository.findByName("absent-type"));
    }

    @Test
    void shouldDeletePetTypeWithoutDependentPets() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("jpa-unused-type");
        petTypeRepository.save(petType);
        entityManager.flush();

        // Act
        petTypeRepository.delete(petType);
        entityManager.flush();

        // Assert
        assertNull(petTypeRepository.findById(petType.getId()));
    }

    @Test
    void shouldDeleteDetachedPetTypeWithoutDependentPets() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("jpa-detached-type");
        petTypeRepository.save(petType);
        entityManager.flush();
        entityManager.clear();

        // Act
        petTypeRepository.delete(petType);
        entityManager.flush();

        // Assert
        assertNull(petTypeRepository.findById(petType.getId()));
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
    }

    @Test
    void shouldSearchAndSaveSpecialties() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("jpa-test-specialty");

        // Act
        specialtyRepository.save(specialty);
        entityManager.flush();
        specialty.setName("updated-jpa-test-specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals(4, specialtyRepository.findAll().size());
        assertEquals(1, specialtyRepository.findSpecialtiesByNameIn(Set.of("radiology")).size());
        assertEquals("updated-jpa-test-specialty", specialtyRepository.findById(specialty.getId()).getName());
        assertTrue(specialtyRepository.findSpecialtiesByNameIn(Set.of("absent")).isEmpty());
        assertNull(specialtyRepository.findById(-1));
    }

    @Test
    void shouldDeleteSpecialtyAndItsVetLinks() {
        // Arrange
        Specialty specialty = specialtyRepository.findById(1);

        // Act
        specialtyRepository.delete(specialty);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE specialty_id=1", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM specialties WHERE id=1", Integer.class));
    }

    @Test
    void shouldDeleteDetachedSpecialtyWithoutVetLinks() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("detached-jpa-specialty");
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
    void shouldInsertAndUpdateUserAndRoles() {
        // Arrange
        User user = new User();
        user.setUsername("jpa-test-user");
        user.setPassword("initial-password");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));

        // Act
        userRepository.save(user);
        entityManager.flush();
        user.setPassword("updated-password");
        userRepository.save(user);
        entityManager.flush();
        entityManager.clear();

        // Assert
        User saved = entityManager.find(User.class, "jpa-test-user");
        assertEquals("updated-password", saved.getPassword());
        assertEquals("ROLE_TEST", saved.getRoles().iterator().next().getName());
    }

    @Test
    void shouldFindSaveAndDeleteVetWithSpecialties() {
        // Arrange
        Vet newVet = new Vet();
        newVet.setFirstName("JPA");
        newVet.setLastName("Vet");
        newVet.addSpecialty(specialtyRepository.findById(2));

        // Act
        Vet existingVet = vetRepository.findById(3);
        Collection<Vet> existingVets = vetRepository.findAll();
        vetRepository.save(newVet);
        entityManager.flush();
        newVet.setLastName("UpdatedJPA");
        vetRepository.save(newVet);
        entityManager.flush();
        vetRepository.delete(newVet);
        entityManager.flush();

        // Assert
        assertEquals("Douglas", existingVet.getLastName());
        assertEquals(6, existingVets.size());
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM vets WHERE last_name='UpdatedJPA'", Integer.class));
    }

    @Test
    void shouldDeleteDetachedVetWithoutSpecialties() {
        // Arrange
        Vet vet = new Vet();
        vet.setFirstName("Detached");
        vet.setLastName("Vet");
        vetRepository.save(vet);
        entityManager.flush();
        entityManager.clear();

        // Act
        vetRepository.delete(vet);
        entityManager.flush();

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vets WHERE id=?", Integer.class, vet.getId()));
    }

    @Test
    void shouldInsertAndUpdateVisit() {
        // Arrange
        Visit visit = new Visit();
        visit.setPet(petRepository.findById(7));
        visit.setDate(LocalDate.of(2022, 8, 9));
        visit.setDescription("JPA inserted visit");

        // Act
        visitRepository.save(visit);
        entityManager.flush();
        visit.setDescription("JPA updated visit");
        visitRepository.save(visit);
        entityManager.flush();
        entityManager.clear();

        // Assert
        assertEquals("JPA updated visit", visitRepository.findById(visit.getId()).getDescription());
    }

    @Test
    void shouldReadVisitsAndFindThemByPet() {
        // Arrange

        // Act
        Collection<Visit> visits = visitRepository.findAll();
        List<Visit> petVisits = visitRepository.findByPetId(7);
        Visit visit = visitRepository.findById(1);

        // Assert
        assertEquals(4, visits.size());
        assertEquals(2, petVisits.size());
        assertEquals("rabies shot", visit.getDescription());
        assertTrue(petVisits.stream().allMatch(item -> item.getPet().getId().equals(7)));
    }

    @Test
    @Tag("suspected-bug")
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
    @Tag("suspected-bug")
    void shouldFindSaveUpdateAndDeleteVisit() {
        // Arrange
        Visit visit = new Visit();
        visit.setPet(petRepository.findById(7));
        visit.setDate(LocalDate.of(2022, 8, 9));
        visit.setDescription("JPA visit");

        // Act
        List<Visit> existingPetVisits = visitRepository.findByPetId(7);
        Collection<Visit> allVisits = visitRepository.findAll();
        Visit existingVisit = visitRepository.findById(1);
        visitRepository.save(visit);
        entityManager.flush();
        visit.setDescription("Updated JPA visit");
        visitRepository.save(visit);
        entityManager.flush();
        entityManager.clear();
        Visit saved = visitRepository.findById(visit.getId());
        visitRepository.delete(saved);
        entityManager.flush();

        // Assert
        assertEquals(2, existingPetVisits.size());
        assertEquals(4, allVisits.size());
        assertNotNull(existingVisit);
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE id=?", Integer.class, visit.getId()));
    }
}

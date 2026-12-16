package org.springframework.samples.petclinic.repository.jdbc;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.orm.ObjectRetrievalFailureException;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.jpa.show-sql=false",
    "spring.datasource.url=jdbc:h2:mem:petclinic-jdbc;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class JdbcRepositoryIntegrationTest {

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

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldLoadOwnerWithSortedPetsAndVisits() {
        // Arrange

        // Act
        Owner owner = ownerRepository.findById(6);

        // Assert
        assertEquals("Coleman", owner.getLastName());
        assertEquals(List.of("Max", "Samantha"), owner.getPets().stream().map(Pet::getName).toList());
        assertEquals(2, owner.getPet("max").getVisits().size());
        assertEquals("neutered", owner.getPet("Max").getVisits().get(0).getDescription());
    }

    @Test
    void shouldFindOwnersByPrefixAndPageThem() {
        // Arrange

        // Act
        Collection<Owner> matches = ownerRepository.findByLastName("Dav");
        Page<Owner> page = ownerRepository.findByLastName("Dav", PageRequest.of(1, 1));

        // Assert
        assertEquals(2, matches.size());
        assertEquals(2, page.getTotalElements());
        assertEquals(1, page.getNumberOfElements());
        assertEquals("Davis", page.getContent().get(0).getLastName());
    }

    @Test
    void shouldFindAllOwnersAndPageResults() {
        // Arrange

        // Act
        Collection<Owner> owners = ownerRepository.findAll();
        Page<Owner> page = ownerRepository.findAll(PageRequest.of(0, 3));

        // Assert
        assertEquals(10, owners.size());
        assertTrue(owners.stream().anyMatch(owner -> !owner.getPets().isEmpty()));
        assertEquals(10, page.getTotalElements());
        assertEquals(3, page.getNumberOfElements());
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("Test");
        owner.setLastName("JdbcOwner");
        owner.setAddress("1 Test Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");

        // Act
        ownerRepository.save(owner);
        owner.setAddress("2 Test Street");
        ownerRepository.save(owner);

        // Assert
        assertNotNull(owner.getId());
        assertEquals("2 Test Street", ownerRepository.findById(owner.getId()).getAddress());
    }

    @Test
    void shouldTranslateMissingOwnerToRetrievalFailure() {
        // Arrange

        // Act and assert
        assertThrows(ObjectRetrievalFailureException.class, () -> ownerRepository.findById(-1));
    }

    @Test
    void shouldDeleteOwnerWithPetAndVisitChildren() {
        // Arrange
        Owner owner = ownerRepository.findById(6);

        // Act
        ownerRepository.delete(owner);

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM owners WHERE id=6", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE owner_id=6", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id IN (7, 8)", Integer.class));
    }

    @Test
    void shouldDeleteOwnerWithoutChildren() {
        // Arrange
        Owner owner = new Owner();
        owner.setFirstName("No");
        owner.setLastName("Pets");
        owner.setAddress("3 Test Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");
        ownerRepository.save(owner);

        // Act
        ownerRepository.delete(owner);

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM owners WHERE id=?", Integer.class, owner.getId()));
    }

    @Test
    void shouldLoadPetAndRelatedOwnerAndType() {
        // Arrange

        // Act
        Pet pet = petRepository.findById(1);

        // Assert
        assertEquals("Leo", pet.getName());
        assertEquals("George", pet.getOwner().getFirstName());
        assertEquals("cat", pet.getType().getName());
    }

    @Test
    void shouldFindAllPetsWithTheirOwnerAndType() {
        // Arrange

        // Act
        Collection<Pet> pets = petRepository.findAll();

        // Assert
        assertEquals(13, pets.size());
        Pet firstPet = pets.stream().filter(pet -> pet.getName().equals("Leo")).findFirst().orElseThrow();
        assertEquals("George", firstPet.getOwner().getFirstName());
        assertEquals("cat", firstPet.getType().getName());
    }

    @Test
    void shouldInsertAndUpdatePet() {
        // Arrange
        Pet pet = new Pet();
        pet.setName("Jdbc test pet");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(petTypeRepository.findById(1));
        pet.setOwner(ownerRepository.findById(1));

        // Act
        petRepository.save(pet);
        pet.setName("Updated JDBC pet");
        petRepository.save(pet);

        // Assert
        assertNotNull(pet.getId());
        assertEquals("Updated JDBC pet", petRepository.findById(pet.getId()).getName());
    }

    @Test
    void shouldTranslateMissingPetToRetrievalFailure() {
        // Arrange

        // Act and assert
        assertThrows(ObjectRetrievalFailureException.class, () -> petRepository.findById(-1));
    }

    @Test
    void shouldDeletePetAndItsVisits() {
        // Arrange
        Pet pet = petRepository.findById(7);
        assertEquals(2, pet.getVisits().size());

        // Act
        petRepository.delete(pet);

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE id=7", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id=7", Integer.class));
    }

    @Test
    void shouldFindPetTypesAndInsertThenUpdateOne() {
        // Arrange
        PetType petType = new PetType();
        petType.setName("test-animal");

        // Act
        petTypeRepository.save(petType);
        petType.setName("updated-test-animal");
        petTypeRepository.save(petType);

        // Assert
        assertEquals("updated-test-animal", petTypeRepository.findById(petType.getId()).getName());
        assertEquals(petType.getId(), petTypeRepository.findByName("updated-test-animal").getId());
        assertTrue(petTypeRepository.findAll().size() >= 7);
        assertTrue(petRepository.findPetTypes().stream().anyMatch(type -> type.getId().equals(petType.getId())));
    }

    @Test
    void shouldDeletePetTypeWithDependentPetsAndVisits() {
        // Arrange
        PetType petType = petTypeRepository.findById(1);
        assertTrue(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE type_id=1", Integer.class) > 0);

        // Act
        petTypeRepository.delete(petType);

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE type_id=1", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM types WHERE id=1", Integer.class));
    }

    @Test
    void shouldFindSpecialtiesByNamesAndInsertThenUpdate() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("test-specialty");

        // Act
        specialtyRepository.save(specialty);
        specialty.setName("updated-test-specialty");
        specialtyRepository.save(specialty);
        List<Specialty> selected = specialtyRepository.findSpecialtiesByNameIn(
            Set.of("updated-test-specialty", "radiology"));

        // Assert
        assertEquals(2, selected.size());
        assertEquals("updated-test-specialty", specialtyRepository.findById(specialty.getId()).getName());
        assertEquals(4, specialtyRepository.findAll().size());
    }

    @Test
    void shouldTranslateMissingSpecialtyToRetrievalFailure() {
        // Arrange

        // Act and assert
        assertThrows(ObjectRetrievalFailureException.class, () -> specialtyRepository.findById(-1));
    }

    @Test
    void shouldDeleteSpecialtyAndItsVetLinks() {
        // Arrange
        Specialty specialty = specialtyRepository.findById(1);

        // Act
        specialtyRepository.delete(specialty);

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE specialty_id=1", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM specialties WHERE id=1", Integer.class));
    }

    @Test
    void shouldInsertAndUpdateUserAndRoles() {
        // Arrange
        User user = new User();
        user.setUsername("jdbc-test-user");
        user.setPassword("initial-password");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));

        // Act
        userRepository.save(user);
        user.setPassword("updated-password");
        userRepository.save(user);

        // Assert
        assertEquals("updated-password", jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username='jdbc-test-user'", String.class));
        assertEquals(1, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username='jdbc-test-user' AND role='ROLE_TEST'", Integer.class));
    }

    @Test
    void shouldSkipNullRoleNamesWhenSavingUser() {
        // Arrange
        User user = new User();
        user.setUsername("jdbc-user-without-role-name");
        user.setPassword("password");
        user.setEnabled(true);
        Role role = new Role();
        role.setUser(user);
        user.setRoles(Set.of(role));

        // Act
        userRepository.save(user);

        // Assert
        assertEquals(1, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE username='jdbc-user-without-role-name'", Integer.class));
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username='jdbc-user-without-role-name'", Integer.class));
    }

    @Test
    void shouldReadAndUpdateVetSpecialtiesThenDeleteVet() {
        // Arrange
        Vet vet = vetRepository.findById(3);
        assertEquals("Douglas", vetRepository.findById(3).getLastName());
        assertEquals(2, vet.getNrOfSpecialties());
        Vet newVet = new Vet();
        newVet.setFirstName("Test");
        newVet.setLastName("JdbcVet");
        newVet.addSpecialty(specialtyRepository.findById(2));
        Specialty unsavedSpecialty = new Specialty();
        unsavedSpecialty.setName("not-yet-persisted");
        newVet.addSpecialty(unsavedSpecialty);

        // Act
        vetRepository.save(newVet);
        newVet.setLastName("UpdatedJdbcVet");
        vetRepository.save(newVet);
        Vet saved = vetRepository.findById(newVet.getId());
        vetRepository.delete(saved);

        // Assert
        assertEquals("UpdatedJdbcVet", saved.getLastName());
        assertEquals(1, saved.getNrOfSpecialties());
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vets WHERE id=?", Integer.class, newVet.getId()));
        assertEquals(6, vetRepository.findAll().size());
    }

    @Test
    void shouldSaveVisitAndReadVisitGraphByPetAndId() {
        // Arrange
        Pet pet = petRepository.findById(7);
        Visit visit = new Visit();
        visit.setPet(pet);
        visit.setDate(LocalDate.of(2021, 6, 7));
        visit.setDescription("JDBC visit");

        // Act
        visitRepository.save(visit);
        visit.setDescription("Updated JDBC visit");
        visitRepository.save(visit);
        Visit reloaded = visitRepository.findById(visit.getId());
        List<Visit> petVisits = visitRepository.findByPetId(7);

        // Assert
        assertEquals("Updated JDBC visit", reloaded.getDescription());
        assertEquals("Samantha", reloaded.getPet().getName());
        assertEquals(3, petVisits.size());
        assertEquals(1, visitRepository.findAll().stream()
            .filter(saved -> saved.getId().equals(visit.getId())).count());
        assertEquals(pet.getId(), petVisits.get(0).getPet().getId());
    }

    @Test
    void shouldDeleteVisitAndTranslateMissingVisit() {
        // Arrange
        Visit visit = visitRepository.findById(1);

        // Act
        visitRepository.delete(visit);

        // Assert
        assertEquals(0, jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE id=1", Integer.class));
        assertThrows(ObjectRetrievalFailureException.class, () -> visitRepository.findById(-1));
    }

    @Test
    void shouldTranslateMissingPetTypeAndVet() {
        // Arrange

        // Act and assert
        assertThrows(ObjectRetrievalFailureException.class, () -> petTypeRepository.findById(-1));
        assertThrows(ObjectRetrievalFailureException.class, () -> petTypeRepository.findByName("missing"));
        assertThrows(ObjectRetrievalFailureException.class, () -> vetRepository.findById(-1));
    }
}

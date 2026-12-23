package org.springframework.samples.petclinic.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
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
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic_jdbc;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE")
@AutoConfigureMockMvc
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class RepositoryJdbcIntegrationTest {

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
    void shouldFindOwnersByPrefixAndReturnPages() {
        List<Owner> matches = List.copyOf(ownerRepository.findByLastName("Dav"));
        var page = ownerRepository.findByLastName("Dav", org.springframework.data.domain.PageRequest.of(0, 1));
        var emptyPage = ownerRepository.findByLastName("NoSuchOwner",
            org.springframework.data.domain.PageRequest.of(0, 5));

        assertThat(matches).extracting(Owner::getLastName).containsExactlyInAnyOrder("Davis", "Davis");
        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getContent()).hasSize(1);
        assertThat(emptyPage.getContent()).isEmpty();
        assertThat(ownerRepository.findAll()).hasSize(10);
    }

    @Test
    void shouldLoadOwnerPetVisitsAndJdbcPetKeys() {
        Owner ownerWithVisits = ownerRepository.findById(6);
        Owner ownerWithoutVisits = ownerRepository.findById(1);
        Pet petWithVisits = ownerWithVisits.getPets().get(0);
        Pet petWithoutVisits = ownerWithoutVisits.getPets().get(0);

        assertThat(ownerWithVisits.getPets()).extracting(Pet::getName).containsExactly("Max", "Samantha");
        assertThat(ownerWithVisits.getPets()).extracting(Pet::getVisits).flatExtracting(visits -> visits)
            .extracting(Visit::getDescription)
            .contains("rabies shot", "neutered", "spayed");
        assertThat(petWithVisits).isInstanceOf(org.springframework.samples.petclinic.repository.jdbc.JdbcPet.class);
        assertThat(((org.springframework.samples.petclinic.repository.jdbc.JdbcPet) petWithVisits).getOwnerId())
            .isEqualTo(ownerWithVisits.getId());
        assertThat(((org.springframework.samples.petclinic.repository.jdbc.JdbcPet) petWithVisits).getTypeId())
            .isEqualTo(petWithVisits.getType().getId());
        assertThat(petWithoutVisits.getVisits()).isEmpty();
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        Owner owner = createOwner("Ada", "Lovelace");

        ownerRepository.save(owner);
        owner.setCity("Oxford");
        ownerRepository.save(owner);

        Owner persisted = ownerRepository.findById(owner.getId());
        assertThat(persisted.getFirstName()).isEqualTo("Ada");
        assertThat(persisted.getCity()).isEqualTo("Oxford");
    }

    @Test
    void shouldReturnEmptyOwnerSearchAndTranslateMissingOwner() {
        assertThat(ownerRepository.findByLastName("NoSuchOwner")).isEmpty();
        assertThatExceptionOfType(ObjectRetrievalFailureException.class)
            .isThrownBy(() -> ownerRepository.findById(-1));
    }

    @Test
    void shouldDeleteOwnerWithPetAndVisitRows() {
        Owner owner = ownerRepository.findById(6);
        Integer ownerId = owner.getId();
        List<Integer> petIds = owner.getPets().stream().map(Pet::getId).toList();

        ownerRepository.delete(owner);

        assertThat(count("SELECT COUNT(*) FROM owners WHERE id = ?", ownerId)).isZero();
        for (Integer petId : petIds) {
            assertThat(count("SELECT COUNT(*) FROM pets WHERE id = ?", petId)).isZero();
            assertThat(count("SELECT COUNT(*) FROM visits WHERE pet_id = ?", petId)).isZero();
        }
    }

    @Test
    void shouldReadPetsWithOwnerAndTypeAndHandleMissingPet() {
        Pet pet = petRepository.findById(7);
        List<Pet> pets = List.copyOf(petRepository.findAll());

        assertThat(pet.getName()).isEqualTo("Samantha");
        assertThat(pet.getOwner().getLastName()).isEqualTo("Coleman");
        assertThat(pet.getType().getName()).isEqualTo("cat");
        assertThat(pets).hasSize(13);
        assertThat(pets).allSatisfy(found -> {
            assertThat(found.getOwner()).isNotNull();
            assertThat(found.getType()).isNotNull();
        });
        assertThatExceptionOfType(ObjectRetrievalFailureException.class)
            .isThrownBy(() -> petRepository.findById(-1));
    }

    @Test
    void shouldInsertUpdateAndDeletePet() {
        Owner owner = ownerRepository.findById(1);
        PetType type = petTypeRepository.findById(1);
        Pet pet = createPet("New JDBC pet", owner, type);

        petRepository.save(pet);
        pet.setName("Updated JDBC pet");
        petRepository.save(pet);

        Pet persisted = petRepository.findById(pet.getId());
        assertThat(persisted.getName()).isEqualTo("Updated JDBC pet");
        petRepository.delete(persisted);
        assertThat(count("SELECT COUNT(*) FROM pets WHERE id = ?", pet.getId())).isZero();
    }

    @Test
    void shouldReadAndUpdatePetTypes() {
        List<PetType> petTypes = List.copyOf(petRepository.findPetTypes());
        PetType newType = new PetType();
        newType.setName("guinea pig");
        petTypeRepository.save(newType);
        newType.setName("gerbil");
        petTypeRepository.save(newType);

        assertThat(petTypes).extracting(PetType::getName)
            .containsExactly("bird", "cat", "dog", "hamster", "lizard", "snake");
        assertThat(petTypeRepository.findById(newType.getId()).getName()).isEqualTo("gerbil");
        assertThat(petTypeRepository.findByName("gerbil").getId()).isEqualTo(newType.getId());
        assertThat(petTypeRepository.findAll()).extracting(PetType::getName).contains("gerbil");
        assertThatExceptionOfType(ObjectRetrievalFailureException.class)
            .isThrownBy(() -> petTypeRepository.findById(-1));
        assertThatExceptionOfType(ObjectRetrievalFailureException.class)
            .isThrownBy(() -> petTypeRepository.findByName("NoSuchType"));
    }

    @Test
    void shouldDeletePetTypeAndCascadePetsAndVisits() {
        PetType type = petTypeRepository.findByName("cat");
        List<Integer> petIds = jdbcTemplate.queryForList(
            "SELECT id FROM pets WHERE type_id = ?", Integer.class, type.getId());

        petTypeRepository.delete(type);

        assertThat(count("SELECT COUNT(*) FROM types WHERE id = ?", type.getId())).isZero();
        for (Integer petId : petIds) {
            assertThat(count("SELECT COUNT(*) FROM pets WHERE id = ?", petId)).isZero();
            assertThat(count("SELECT COUNT(*) FROM visits WHERE pet_id = ?", petId)).isZero();
        }
    }

    @Test
    void shouldSaveUpdateSearchAndDeleteSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("acupuncture");
        specialtyRepository.save(specialty);
        specialty.setName("animal acupuncture");
        specialtyRepository.save(specialty);

        assertThat(specialtyRepository.findById(specialty.getId()).getName()).isEqualTo("animal acupuncture");
        assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery", "animal acupuncture")))
            .extracting(Specialty::getName).containsExactlyInAnyOrder("surgery", "animal acupuncture");
        assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("missing"))).isEmpty();
        specialtyRepository.delete(specialtyRepository.findById(1));
        assertThat(count("SELECT COUNT(*) FROM specialties WHERE id = 1")).isZero();
        assertThat(count("SELECT COUNT(*) FROM vet_specialties WHERE specialty_id = 1")).isZero();
    }

    @Test
    void shouldReadAndUpdateVetSpecialties() {
        Vet seeded = vetRepository.findById(3);
        List<Vet> vets = List.copyOf(vetRepository.findAll());
        Vet newVet = new Vet();
        newVet.setFirstName("Katherine");
        newVet.setLastName("Johnson");
        newVet.addSpecialty(specialtyRepository.findById(1));
        vetRepository.save(newVet);

        assertThat(seeded.getSpecialties()).extracting(Specialty::getName)
            .containsExactlyInAnyOrder("surgery", "dentistry");
        assertThat(vets).hasSize(6);
        assertThat(vetRepository.findById(newVet.getId()).getSpecialties())
            .extracting(Specialty::getName).containsExactly("radiology");

        newVet.clearSpecialties();
        vetRepository.save(newVet);
        assertThat(vetRepository.findById(newVet.getId()).getSpecialties()).isEmpty();

        vetRepository.delete(newVet);
        assertThat(count("SELECT COUNT(*) FROM vets WHERE id = ?", newVet.getId())).isZero();
    }

    @Test
    void shouldInsertUpdateReadAndDeleteVisitWithRelatedPet() {
        Pet pet = petRepository.findById(7);
        Visit visit = createVisit("initial JDBC visit", pet);
        visitRepository.save(visit);
        visit.setDescription("updated JDBC visit");
        visitRepository.save(visit);

        assertThat(visitRepository.findById(visit.getId()).getDescription()).isEqualTo("updated JDBC visit");
        assertThat(visitRepository.findById(visit.getId()).getPet().getType().getName()).isEqualTo("cat");
        assertThat(visitRepository.findByPetId(pet.getId())).extracting(Visit::getDescription)
            .contains("updated JDBC visit");
        assertThat(visitRepository.findAll()).extracting(Visit::getId).contains(visit.getId());

        visitRepository.delete(visit);
        assertThat(count("SELECT COUNT(*) FROM visits WHERE id = ?", visit.getId())).isZero();
    }

    @Test
    void shouldSaveUserAndReplaceItsRoles() {
        User user = new User();
        user.setUsername("jdbc-user");
        user.setPassword("initial");
        user.setEnabled(true);
        Role validRole = new Role();
        validRole.setName("ROLE_FIRST");
        Role unnamedRole = new Role();
        user.setRoles(Set.of(validRole, unnamedRole));

        userRepository.save(user);
        user.setPassword("updated");
        Role replacementRole = new Role();
        replacementRole.setName("ROLE_SECOND");
        user.setRoles(Set.of(replacementRole));
        userRepository.save(user);

        assertThat(jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username = ?", String.class, "jdbc-user")).isEqualTo("updated");
        assertThat(jdbcTemplate.queryForList(
            "SELECT role FROM roles WHERE username = ?", String.class, "jdbc-user"))
            .containsExactly("ROLE_SECOND");
    }

    private static Owner createOwner(String firstName, String lastName) {
        Owner owner = new Owner();
        owner.setFirstName(firstName);
        owner.setLastName(lastName);
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        return owner;
    }

    private static Pet createPet(String name, Owner owner, PetType type) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setBirthDate(LocalDate.of(2017, 5, 6));
        pet.setOwner(owner);
        pet.setType(type);
        return pet;
    }

    private static Visit createVisit(String description, Pet pet) {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 6, 7));
        visit.setDescription(description);
        visit.setPet(pet);
        return visit;
    }

    private int count(String sql, Integer id) {
        return jdbcTemplate.queryForObject(sql, Integer.class, id);
    }

    private int count(String sql) {
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
}

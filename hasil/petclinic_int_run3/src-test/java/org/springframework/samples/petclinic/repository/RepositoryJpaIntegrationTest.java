package org.springframework.samples.petclinic.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.FlushModeType;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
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

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic_jpa;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE")
@AutoConfigureMockMvc
@ActiveProfiles({"h2", "jpa"})
@Transactional
class RepositoryJpaIntegrationTest {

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
    private EntityManager entityManager;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldFindAndPageOwnersByLastNamePrefix() {
        List<Owner> matches = List.copyOf(ownerRepository.findByLastName("Dav"));
        Page<Owner> page = ownerRepository.findByLastName("Dav", PageRequest.of(0, 1));
        Page<Owner> emptyPage = ownerRepository.findByLastName("Missing", PageRequest.of(0, 5));

        assertThat(matches).extracting(Owner::getLastName).containsExactlyInAnyOrder("Davis", "Davis");
        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getContent()).hasSize(1);
        assertThat(emptyPage.getContent()).isEmpty();
        assertThat(ownerRepository.findAll()).hasSize(10);
        assertThat(ownerRepository.findAll(PageRequest.of(1, 4)).getContent()).hasSize(4);
    }

    @Test
    void shouldLoadOwnerPetsAndVisits() {
        Owner owner = ownerRepository.findById(6);

        assertThat(owner.getLastName()).isEqualTo("Coleman");
        assertThat(owner.getPets()).extracting(Pet::getName).containsExactly("Max", "Samantha");
        assertThat(owner.getPets()).extracting(Pet::getVisits).flatExtracting(visits -> visits)
            .extracting(Visit::getDescription)
            .contains("rabies shot", "neutered", "spayed");
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        Owner owner = createOwner();
        ownerRepository.save(owner);
        Integer ownerId = owner.getId();
        owner.setCity("Oxford");
        ownerRepository.save(owner);
        entityManager.flush();
        entityManager.clear();

        assertThat(ownerId).isNotNull();
        assertThat(ownerRepository.findById(ownerId).getCity()).isEqualTo("Oxford");
    }

    @Test
    void shouldTranslateMissingOwnerResultToSpringDataException() {
        assertThatExceptionOfType(EmptyResultDataAccessException.class)
            .isThrownBy(() -> ownerRepository.findById(-1));
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteOwnerAndItsPets() {
        Owner owner = ownerRepository.findById(6);
        Integer ownerId = owner.getId();
        List<Integer> petIds = owner.getPets().stream().map(Pet::getId).toList();

        ownerRepository.delete(owner);
        entityManager.flush();
        entityManager.clear();

        assertThat(ownerRepository.findAll()).extracting(Owner::getId).doesNotContain(ownerId);
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE owner_id = ?",
            Integer.class, ownerId)).isZero();
        for (Integer petId : petIds) {
            assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id = ?",
                Integer.class, petId)).isZero();
        }
    }

    @Test
    void shouldDeleteOwnerWithoutPets() {
        Owner owner = createOwner();
        ownerRepository.save(owner);
        Integer ownerId = owner.getId();

        ownerRepository.delete(owner);
        entityManager.flush();
        entityManager.clear();

        assertThat(ownerRepository.findAll()).extracting(Owner::getId).doesNotContain(ownerId);
    }

    @Test
    void shouldDeleteDetachedOwnerWithoutPets() {
        Owner owner = createOwner();
        ownerRepository.save(owner);
        entityManager.flush();
        Integer ownerId = owner.getId();
        entityManager.detach(owner);

        ownerRepository.delete(owner);
        entityManager.flush();
        entityManager.clear();

        assertThat(ownerRepository.findByLastName("Lovelace")).isEmpty();
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM owners WHERE id = ?",
            Integer.class, ownerId)).isZero();
    }

    @Test
    void shouldFindPetsAndPetTypes() {
        assertThat(petRepository.findById(7).getName()).isEqualTo("Samantha");
        assertThat(petRepository.findById(-1)).isNull();
        assertThat(petRepository.findAll()).hasSize(13);
        assertThat(petRepository.findPetTypes()).extracting(PetType::getName)
            .containsExactly("bird", "cat", "dog", "hamster", "lizard", "snake");
    }

    @Test
    void shouldInsertAndUpdatePet() {
        Pet pet = createPet("JPA integration pet", ownerRepository.findById(1), petTypeRepository.findById(1));
        petRepository.save(pet);
        Integer petId = pet.getId();
        pet.setName("Updated JPA pet");
        petRepository.save(pet);
        entityManager.flush();
        entityManager.clear();

        assertThat(petId).isNotNull();
        assertThat(petRepository.findById(petId).getName()).isEqualTo("Updated JPA pet");
    }

    @Test
    void shouldDeletePetByUnmanagedReference() {
        Pet pet = petRepository.findById(7);
        Integer petId = pet.getId();
        Pet reference = new Pet();
        reference.setId(petId);

        petRepository.delete(reference);
        entityManager.flush();
        entityManager.clear();

        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedPetWithoutVisits() {
        Pet pet = createPet("managed JPA pet", ownerRepository.findById(1), petTypeRepository.findById(1));
        petRepository.save(pet);
        entityManager.flush();
        Integer petId = pet.getId();

        petRepository.delete(pet);
        entityManager.flush();
        entityManager.clear();

        assertThat(petRepository.findById(petId)).isNull();
    }

    @Test
    void shouldDeleteManagedPetAndVisitRows() {
        Pet pet = createPet("managed JPA pet", ownerRepository.findById(1), petTypeRepository.findById(1));
        petRepository.save(pet);
        Visit visit = createVisit("managed pet visit", pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();

        petRepository.delete(pet);

        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE id = ?",
            Integer.class, petId)).isZero();
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id = ?",
            Integer.class, petId)).isZero();
    }

    @Test
    void shouldSaveUpdateAndDeletePetType() {
        PetType petType = new PetType();
        petType.setName("guinea pig");
        petTypeRepository.save(petType);
        Integer petTypeId = petType.getId();
        petType.setName("gerbil");
        petTypeRepository.save(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(petTypeRepository.findById(petTypeId).getName()).isEqualTo("gerbil");
        assertThat(petTypeRepository.findByName("gerbil").getId()).isEqualTo(petTypeId);
        assertThat(petTypeRepository.findAll()).extracting(PetType::getName).contains("gerbil");
        PetType persistedType = petTypeRepository.findById(petTypeId);
        entityManager.detach(persistedType);
        petTypeRepository.delete(persistedType);
        entityManager.flush();
        entityManager.clear();
        assertThat(petTypeRepository.findById(petTypeId)).isNull();
        assertThatExceptionOfType(EmptyResultDataAccessException.class)
            .isThrownBy(() -> petTypeRepository.findByName("missing"));
    }

    @Test
    void shouldDeletePetTypeWithPetAndVisitRows() {
        PetType petType = new PetType();
        petType.setName("temporary type with pets");
        petTypeRepository.save(petType);
        Pet pet = createPet("pet using temporary type", ownerRepository.findById(1), petType);
        petRepository.save(pet);
        visitRepository.save(createVisit("visit for temporary pet", pet));
        entityManager.flush();
        Integer typeId = petType.getId();
        Integer petId = pet.getId();
        entityManager.setFlushMode(FlushModeType.COMMIT);

        petTypeRepository.delete(petType);

        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM types WHERE id = ?",
            Integer.class, typeId)).isZero();
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE id = ?",
            Integer.class, petId)).isZero();
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id = ?",
            Integer.class, petId)).isZero();
        entityManager.setFlushMode(FlushModeType.AUTO);
    }

    @Test
    void shouldFindSaveAndDeleteSpecialties() {
        Specialty specialty = new Specialty();
        specialty.setName("acupuncture");
        specialtyRepository.save(specialty);
        Integer specialtyId = specialty.getId();
        specialty.setName("animal acupuncture");
        specialtyRepository.save(specialty);

        assertThat(specialtyRepository.findById(specialtyId).getName()).isEqualTo("animal acupuncture");
        assertThat(specialtyRepository.findAll()).extracting(Specialty::getId).contains(specialtyId);
        assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery", "animal acupuncture")))
            .extracting(Specialty::getName).containsExactlyInAnyOrder("surgery", "animal acupuncture");
        assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("missing"))).isEmpty();
        specialtyRepository.delete(specialty);
        entityManager.flush();
        entityManager.clear();
        assertThat(specialtyRepository.findById(specialtyId)).isNull();
    }

    @Test
    void shouldDeleteDetachedSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("detached specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        Integer specialtyId = specialty.getId();
        entityManager.detach(specialty);

        specialtyRepository.delete(specialty);
        entityManager.flush();
        entityManager.clear();

        assertThat(specialtyRepository.findById(specialtyId)).isNull();
    }

    @Test
    void shouldInsertVetWithSpecialtiesAndDeleteIt() {
        Vet vet = new Vet();
        vet.setFirstName("Katherine");
        vet.setLastName("Johnson");
        vet.addSpecialty(specialtyRepository.findById(1));
        vetRepository.save(vet);
        entityManager.flush();
        entityManager.clear();
        Vet persisted = vetRepository.findById(vet.getId());

        assertThat(vetRepository.findAll()).hasSize(7);
        assertThat(persisted.getSpecialties()).extracting(Specialty::getName).containsExactly("radiology");

        vetRepository.delete(persisted);
        entityManager.flush();
        entityManager.clear();
        assertThat(vetRepository.findById(persisted.getId())).isNull();
    }

    @Test
    void shouldUpdateVet() {
        Vet vet = vetRepository.findById(2);
        vet.setLastName("Updated Leary");
        vetRepository.save(vet);
        entityManager.flush();
        entityManager.clear();

        assertThat(vetRepository.findById(2).getLastName()).isEqualTo("Updated Leary");
    }

    @Test
    void shouldUpdateVetAndDeleteDetachedVet() {
        Vet vet = vetRepository.findById(2);
        vet.setLastName("Updated Leary");
        vetRepository.save(vet);
        entityManager.flush();
        entityManager.clear();

        Vet updated = vetRepository.findById(2);
        assertThat(updated.getLastName()).isEqualTo("Updated Leary");
        entityManager.detach(updated);
        vetRepository.delete(updated);
        entityManager.flush();
        entityManager.clear();

        assertThat(vetRepository.findById(2)).isNull();
    }

    @Test
    void shouldInsertUpdateAndReadVisit() {
        Pet pet = petRepository.findById(7);
        Visit visit = createVisit("initial visit", pet);
        visitRepository.save(visit);
        Integer visitId = visit.getId();
        visit.setDescription("updated visit");
        visitRepository.save(visit);
        entityManager.flush();
        entityManager.clear();

        assertThat(visitId).isNotNull();
        assertThat(visitRepository.findById(visitId).getDescription()).isEqualTo("updated visit");
        assertThat(visitRepository.findByPetId(pet.getId())).extracting(Visit::getId).contains(visitId);
        assertThat(visitRepository.findAll()).extracting(Visit::getId).contains(visitId);
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteVisitAndMakeItUnfindable() {
        Pet pet = petRepository.findById(7);
        Visit visit = createVisit("visit to delete", pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer visitId = visit.getId();
        entityManager.clear();

        visitRepository.delete(visitRepository.findById(visitId));
        entityManager.flush();
        entityManager.clear();
        assertThat(visitRepository.findById(visitId)).isNull();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedVisitFromDatabase() {
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();

        visitRepository.delete(visit);
        entityManager.flush();

        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE id = ?",
            Integer.class, visitId)).isZero();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedVisitFromDatabase() {
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();
        entityManager.detach(visit);

        visitRepository.delete(visit);
        entityManager.flush();

        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE id = ?",
            Integer.class, visitId)).isZero();
    }

    @Test
    void shouldRemoveManagedVisitFromPersistenceContext() {
        Visit visit = visitRepository.findById(1);

        visitRepository.delete(visit);

        assertThat(entityManager.contains(visit)).isFalse();
    }

    @Test
    void shouldInsertAndUpdateUserWithRoles() {
        User user = new User();
        user.setUsername("jpa-user");
        user.setPassword("initial");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));
        userRepository.save(user);
        entityManager.flush();
        entityManager.clear();

        User persisted = entityManager.find(User.class, "jpa-user");
        persisted.setPassword("updated");
        userRepository.save(persisted);
        entityManager.flush();
        entityManager.clear();

        assertThat(entityManager.find(User.class, "jpa-user").getPassword()).isEqualTo("updated");
    }

    private static Owner createOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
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
}

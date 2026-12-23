package org.springframework.samples.petclinic.repository;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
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
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class RepositorySpringDataJpaIntegrationTest {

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
    void shouldFindOwnersByPrefixAndPageThem() {
        List<Owner> matches = List.copyOf(ownerRepository.findByLastName("Dav"));
        Page<Owner> page = ownerRepository.findByLastName("Dav", PageRequest.of(0, 1));
        Page<Owner> emptyPage = ownerRepository.findByLastName("NoSuchOwner", PageRequest.of(0, 5));

        assertThat(matches).extracting(Owner::getLastName).containsExactlyInAnyOrder("Davis", "Davis");
        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getContent()).hasSize(1);
        assertThat(emptyPage.getContent()).isEmpty();
        assertThat(emptyPage.getTotalElements()).isZero();
    }

    @Test
    void shouldLoadOwnerWithSortedPetsAndVisitRelations() {
        Owner owner = ownerRepository.findById(6);

        assertThat(owner.getLastName()).isEqualTo("Coleman");
        assertThat(owner.getPets()).extracting(Pet::getName).containsExactly("Max", "Samantha");
        assertThat(owner.getPets()).extracting(Pet::getVisits).flatExtracting(visits -> visits)
            .extracting(Visit::getDescription)
            .contains("rabies shot", "neutered", "spayed");
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        ownerRepository.save(owner);
        owner.setCity("Oxford");
        ownerRepository.save(owner);
        entityManager.flush();
        entityManager.clear();

        assertThat(owner.getId()).isNotNull();
        assertThat(ownerRepository.findById(owner.getId()).getCity()).isEqualTo("Oxford");
    }

    @Test
    void shouldFindAndUpdatePersistedPetType() {
        PetType petType = new PetType();
        petType.setName("gerbil");

        petTypeRepository.save(petType);
        Integer id = petType.getId();
        petType.setName("guinea pig");
        petTypeRepository.save(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(id).isNotNull();
        assertThat(petTypeRepository.findById(id).getName()).isEqualTo("guinea pig");
        assertThat(petTypeRepository.findByName("guinea pig").getId()).isEqualTo(id);
        assertThat(petTypeRepository.findAll()).extracting(PetType::getName).contains("guinea pig");
    }

    @Test
    void shouldDeletePetTypeWithoutPets() {
        PetType petType = new PetType();
        petType.setName("temporary type");
        petTypeRepository.save(petType);
        entityManager.flush();

        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(petTypeRepository.findById(petType.getId())).isNull();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedPetAndItsVisits() {
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Pet scheduled for deletion");
        pet.setBirthDate(LocalDate.of(2018, 2, 3));
        pet.setOwner(owner);
        pet.setType(petTypeRepository.findById(1));
        petRepository.save(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("visit to delete");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();
        entityManager.detach(pet);

        petRepository.delete(pet);
        entityManager.flush();
        entityManager.clear();

        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    void shouldDeleteUnmanagedPetReferenceAndItsVisits() {
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Pet scheduled for deletion");
        pet.setBirthDate(LocalDate.of(2018, 2, 3));
        pet.setOwner(owner);
        pet.setType(petTypeRepository.findById(1));
        petRepository.save(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("visit to delete");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();
        Pet unmanagedReference = new Pet();
        unmanagedReference.setId(petId);

        petRepository.delete(unmanagedReference);
        entityManager.flush();
        entityManager.clear();

        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedPetAndItsVisits() {
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Managed pet to delete");
        pet.setBirthDate(LocalDate.of(2017, 5, 6));
        pet.setOwner(owner);
        pet.setType(petTypeRepository.findById(1));
        petRepository.save(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 6, 7));
        visit.setDescription("managed pet visit");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();

        petRepository.delete(pet);
        entityManager.flush();
        entityManager.clear();

        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    void shouldDeleteManagedPetAndVisitsFromDatabase() {
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Managed pet to delete");
        pet.setBirthDate(LocalDate.of(2017, 5, 6));
        pet.setOwner(owner);
        pet.setType(petTypeRepository.findById(1));
        petRepository.save(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 6, 7));
        visit.setDescription("managed pet visit");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();

        petRepository.delete(pet);

        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pets WHERE id = ?", Integer.class, petId))
            .isZero();
        assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM visits WHERE pet_id = ?", Integer.class, petId))
            .isZero();
    }

    @Test
    void shouldDeleteManagedPetTypeWithItsPetsAndVisits() {
        PetType petType = new PetType();
        petType.setName("temporary cascade type");
        petTypeRepository.save(petType);
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Pet of temporary type");
        pet.setBirthDate(LocalDate.of(2018, 2, 3));
        pet.setOwner(owner);
        pet.setType(petType);
        petRepository.save(pet);
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("visit of temporary pet");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petTypeId = petType.getId();
        Integer petId = pet.getId();

        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(petTypeRepository.findById(petTypeId)).isNull();
        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedPetTypeWithItsPetsAndVisits() {
        PetType petType = new PetType();
        petType.setName("temporary cascade type");
        petTypeRepository.save(petType);
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Pet of temporary type");
        pet.setBirthDate(LocalDate.of(2018, 2, 3));
        pet.setOwner(owner);
        pet.setType(petType);
        petRepository.save(pet);
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("visit of temporary pet");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer petTypeId = petType.getId();
        Integer petId = pet.getId();
        entityManager.detach(petType);

        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(petTypeRepository.findById(petTypeId)).isNull();
        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    void shouldDeleteDetachedPetTypeWithoutPets() {
        PetType petType = new PetType();
        petType.setName("detached temporary type");
        petTypeRepository.save(petType);
        entityManager.flush();
        Integer petTypeId = petType.getId();
        entityManager.detach(petType);

        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(petTypeRepository.findById(petTypeId)).isNull();
    }

    @Test
    void shouldDeleteDetachedSpecialtyAndItsVetLink() {
        Specialty specialty = specialtyRepository.findById(1);
        Integer specialtyId = specialty.getId();
        entityManager.detach(specialty);

        specialtyRepository.delete(specialty);
        entityManager.flush();
        entityManager.clear();

        assertThat(specialtyRepository.findById(specialtyId)).isNull();
        assertThat(vetRepository.findById(2).getSpecialties())
            .extracting(Specialty::getId)
            .doesNotContain(specialtyId);
    }

    @Test
    void shouldDeleteManagedSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("temporary specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        Integer specialtyId = specialty.getId();

        specialtyRepository.delete(specialty);
        entityManager.flush();
        entityManager.clear();

        assertThat(specialtyRepository.findById(specialtyId)).isNull();
    }

    @Test
    void shouldPersistSpecialtyAndSearchByNames() {
        Specialty specialty = new Specialty();
        specialty.setName("acupuncture");

        specialtyRepository.save(specialty);
        Integer id = specialty.getId();
        List<Specialty> matches = specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery", "acupuncture"));
        List<Specialty> empty = specialtyRepository.findSpecialtiesByNameIn(Set.of("not-a-specialty"));

        assertThat(id).isNotNull();
        assertThat(matches).extracting(Specialty::getName).containsExactlyInAnyOrder("surgery", "acupuncture");
        assertThat(empty).isEmpty();
    }

    @Test
    void shouldInsertVetWithSpecialtiesAndDeleteIt() {
        Specialty specialty = specialtyRepository.findById(1);
        Vet vet = new Vet();
        vet.setFirstName("Grace");
        vet.setLastName("Hopper");
        vet.addSpecialty(specialty);

        vetRepository.save(vet);
        entityManager.flush();
        entityManager.clear();
        Vet persisted = vetRepository.findById(vet.getId());

        assertThat(persisted.getSpecialties()).extracting(Specialty::getName).containsExactly("radiology");

        vetRepository.delete(persisted);
        entityManager.flush();
        entityManager.clear();

        assertThat(vetRepository.findById(vet.getId())).isNull();
    }

    @Test
    void shouldInsertAndUpdateUserRoles() {
        User user = new User();
        user.setUsername("test-user");
        user.setPassword("initial");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));

        userRepository.save(user);
        entityManager.flush();
        entityManager.clear();

        User persisted = entityManager.find(User.class, "test-user");
        persisted.setPassword("updated");
        userRepository.save(persisted);
        entityManager.flush();
        entityManager.clear();
        persisted = entityManager.find(User.class, "test-user");

        assertThat(persisted.getPassword()).isEqualTo("updated");
        assertThat(persisted.getRoles()).extracting(Role::getName)
            .containsExactly("ROLE_TEST");
    }

    @Test
    @Tag("suspected-bug")
    void shouldUpdateSavedUserWithoutDuplicatingItsRole() {
        User user = new User();
        user.setUsername("role-update-user");
        user.setPassword("initial");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));
        userRepository.save(user);

        user.setPassword("updated");
        userRepository.save(user);

        assertThat(entityManager.find(User.class, "role-update-user").getRoles()).hasSize(1);
    }

    @Test
    void shouldDeleteDetachedVisit() {
        Pet pet = petRepository.findById(7);
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2022, 4, 5));
        visit.setDescription("detached visit");
        visit.setPet(pet);
        visitRepository.save(visit);
        entityManager.flush();
        Integer visitId = visit.getId();
        entityManager.detach(visit);

        visitRepository.delete(visit);
        entityManager.flush();
        entityManager.clear();

        assertThat(visitRepository.findById(visitId)).isNull();
    }

    @Test
    void shouldInsertUpdateAndDeleteVisit() {
        Owner owner = ownerRepository.findById(1);
        Pet pet = new Pet();
        pet.setName("Repository test pet");
        pet.setBirthDate(LocalDate.of(2019, 1, 1));
        pet.setOwner(owner);
        pet.setType(petTypeRepository.findById(1));
        petRepository.save(pet);

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2020, 1, 2));
        visit.setDescription("initial visit");
        visit.setPet(pet);
        visitRepository.save(visit);
        visit.setDescription("updated visit");
        visitRepository.save(visit);
        entityManager.flush();
        entityManager.clear();

        List<Visit> visits = visitRepository.findByPetId(pet.getId());
        assertThat(visits).singleElement().extracting(Visit::getDescription).isEqualTo("updated visit");
        assertThat(visitRepository.findById(visit.getId()).getPet().getName()).isEqualTo("Repository test pet");
        assertThat(visitRepository.findAll()).extracting(Visit::getId).contains(visit.getId());

        visitRepository.delete(visitRepository.findById(visit.getId()));
        entityManager.flush();
        entityManager.clear();

        assertThat(visitRepository.findById(visit.getId())).isNull();
        assertThat(visitRepository.findByPetId(pet.getId())).isEmpty();
    }
}

package org.springframework.samples.petclinic.repository.jpa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.util.Set;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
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
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,jpa",
    "spring.datasource.url=jdbc:h2:mem:petclinic_jpa;DB_CLOSE_DELAY=-1"
})
@Transactional
class JpaRepositoryIntegrationTest {

    @Autowired
    private EntityManager entityManager;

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
    void shouldSaveUpdateSearchAndPageOwners() {
        Owner owner = createOwner("JpaOwner");
        ownerRepository.save(owner);
        entityManager.flush();

        assertThat(owner.getId()).isNotNull();
        assertThat(ownerRepository.findById(owner.getId()).getLastName()).isEqualTo("JpaOwner");
        assertThat(ownerRepository.findByLastName("JpaOwner")).extracting(Owner::getId)
            .containsExactly(owner.getId());
        assertThat(ownerRepository.findByLastName("JpaOwner", PageRequest.of(0, 1)).getTotalElements()).isEqualTo(1);
        assertThat(ownerRepository.findAll()).extracting(Owner::getId).contains(owner.getId());
        assertThat(ownerRepository.findAll(PageRequest.of(0, 2)).getContent()).hasSize(2);

        owner.setCity("Updated City");
        ownerRepository.save(owner);
        entityManager.flush();
        assertThat(ownerRepository.findById(owner.getId()).getCity()).isEqualTo("Updated City");
        Integer ownerId = owner.getId();
        ownerRepository.delete(owner);
        entityManager.flush();
        assertThat(entityManager.find(Owner.class, ownerId)).isNull();
    }

    @Test
    void shouldDeleteDetachedOwner() {
        Owner owner = createOwner("JpaDetachedOwner");
        ownerRepository.save(owner);
        entityManager.flush();
        Integer id = owner.getId();
        entityManager.clear();

        Owner detachedOwner = new Owner();
        detachedOwner.setId(id);
        ownerRepository.delete(detachedOwner);

        assertThat(entityManager.find(Owner.class, id)).isNull();
    }

    @Test
    void shouldSaveUpdateAndQueryPetAndVisits() {
        Owner owner = createOwner("JpaPetOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "JpaPet");
        petRepository.save(pet);
        entityManager.flush();

        Pet savedPet = petRepository.findById(pet.getId());
        assertThat(savedPet.getName()).isEqualTo("JpaPet");
        assertThat(petRepository.findPetTypes()).isNotEmpty();
        assertThat(petRepository.findAll()).extracting(Pet::getId).contains(pet.getId());

        Visit visit = createVisit(savedPet, "Jpa visit");
        visitRepository.save(visit);
        entityManager.flush();
        assertThat(visitRepository.findById(visit.getId()).getDescription()).isEqualTo("Jpa visit");
        assertThat(visitRepository.findByPetId(pet.getId())).extracting(Visit::getId).containsExactly(visit.getId());
        assertThat(visitRepository.findAll()).extracting(Visit::getDescription).contains("Jpa visit");

        savedPet.setName("UpdatedJpaPet");
        petRepository.save(savedPet);
        entityManager.flush();
        assertThat(petRepository.findById(pet.getId()).getName()).isEqualTo("UpdatedJpaPet");

        visit.setDescription("Updated Jpa visit");
        visitRepository.save(visit);
        entityManager.flush();
        assertThat(visitRepository.findById(visit.getId()).getDescription()).isEqualTo("Updated Jpa visit");
        visitRepository.delete(visit);
        entityManager.flush();
        assertThat(visitRepository.findById(visit.getId())).isNull();

    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedVisit() {
        Owner owner = createOwner("JpaDetachedVisitOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "JpaDetachedVisitPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Detached visit");
        visitRepository.save(visit);
        entityManager.flush();
        Integer visitId = visit.getId();
        entityManager.clear();

        Visit detachedVisit = visitRepository.findById(visitId);
        entityManager.clear();
        visitRepository.delete(detachedVisit);
        entityManager.flush();

        assertThat(((Number) entityManager.createNativeQuery(
            "SELECT COUNT(*) FROM visits WHERE id = " + visitId).getSingleResult()).intValue()).isZero();
        assertThat(entityManager.find(Visit.class, visitId)).isNull();
    }

    @Test
    void shouldDeleteDetachedPetAndItsVisits() {
        Owner owner = createOwner("JpaDetachedPetOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "JpaDetachedPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Detached pet visit");
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();
        entityManager.clear();

        Pet detachedPet = new Pet();
        detachedPet.setId(petId);
        petRepository.delete(detachedPet);
        entityManager.flush();

        assertThat(entityManager.find(Pet.class, petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedPetAndItsVisits() {
        Owner owner = createOwner("JpaManagedPetOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "JpaManagedPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Managed pet visit");
        visitRepository.save(visit);
        entityManager.flush();

        petRepository.delete(pet);
        entityManager.flush();

        assertThat(entityManager.find(Pet.class, pet.getId())).isNull();
    }

    @Test
    void shouldSaveUpdateFindAndDeletePetType() {
        PetType petType = new PetType();
        petType.setName("JpaTestType");
        petTypeRepository.save(petType);
        entityManager.flush();

        assertThat(petTypeRepository.findById(petType.getId()).getName()).isEqualTo("JpaTestType");
        assertThat(petTypeRepository.findByName("JpaTestType").getId()).isEqualTo(petType.getId());
        assertThat(petTypeRepository.findAll()).extracting(PetType::getName).contains("JpaTestType");

        petType.setName("UpdatedJpaTestType");
        petTypeRepository.save(petType);
        entityManager.flush();
        assertThat(petTypeRepository.findById(petType.getId()).getName()).isEqualTo("UpdatedJpaTestType");
        petTypeRepository.delete(petType);
        entityManager.flush();
        assertThat(petTypeRepository.findById(petType.getId())).isNull();
        assertThatThrownBy(() -> petTypeRepository.findByName("MissingJpaPetType"))
            .isInstanceOf(org.springframework.dao.EmptyResultDataAccessException.class);
    }

    @Test
    void shouldDeletePetTypeWithRelatedPetAndVisit() {
        PetType petType = new PetType();
        petType.setName("JpaCascadeType");
        petTypeRepository.save(petType);
        Owner owner = createOwner("JpaTypeCascadeOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petType, "JpaTypeCascadePet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Type cascade visit");
        visitRepository.save(visit);
        entityManager.flush();
        Integer petTypeId = petType.getId();
        Integer petId = pet.getId();
        Integer visitId = visit.getId();

        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();

        assertThat(entityManager.find(PetType.class, petTypeId)).isNull();
        assertThat(entityManager.find(Pet.class, petId)).isNull();
        assertThat(entityManager.find(Visit.class, visitId)).isNull();
    }

    @Test
    void shouldSaveUpdateSearchAndDeleteSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("JpaTestSpecialty");
        specialtyRepository.save(specialty);
        entityManager.flush();

        assertThat(specialtyRepository.findById(specialty.getId()).getName()).isEqualTo("JpaTestSpecialty");
        assertThat(specialtyRepository.findAll()).extracting(Specialty::getName).contains("JpaTestSpecialty");
        assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("JpaTestSpecialty")))
            .extracting(Specialty::getId).containsExactly(specialty.getId());
        assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("UnknownJpaSpecialty"))).isEmpty();

        specialty.setName("UpdatedJpaTestSpecialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        assertThat(specialtyRepository.findById(specialty.getId()).getName()).isEqualTo("UpdatedJpaTestSpecialty");
        specialtyRepository.delete(specialty);
        entityManager.flush();
        assertThat(specialtyRepository.findById(specialty.getId())).isNull();

        Specialty detachedSpecialty = new Specialty();
        detachedSpecialty.setName("JpaDetachedSpecialty");
        specialtyRepository.save(detachedSpecialty);
        entityManager.flush();
        Integer detachedId = detachedSpecialty.getId();
        entityManager.clear();
        Specialty loaded = specialtyRepository.findById(detachedId);
        entityManager.clear();
        specialtyRepository.delete(loaded);
        entityManager.flush();
        assertThat(entityManager.find(Specialty.class, detachedId)).isNull();
    }

    @Test
    void shouldPersistUserAndMergeExistingUser() {
        User user = new User();
        user.setUsername("jpa-test-user");
        user.setPassword("initial-password");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_JPA_TEST");
        role.setUser(user);
        user.setRoles(Set.of(role));

        userRepository.save(user);
        entityManager.flush();
        assertThat(entityManager.find(User.class, user.getUsername()).getRoles())
            .extracting(Role::getName).containsExactly("ROLE_JPA_TEST");

        user.setPassword("updated-password");
        userRepository.save(user);
        entityManager.flush();
        assertThat(entityManager.find(User.class, user.getUsername()).getPassword()).isEqualTo("updated-password");
    }

    @Test
    void shouldSaveFindAndDeleteVet() {
        Vet vet = new Vet();
        vet.setFirstName("Jpa");
        vet.setLastName("Vet");
        vet.addSpecialty(specialtyRepository.findAll().iterator().next());
        vetRepository.save(vet);
        entityManager.flush();

        assertThat(vetRepository.findById(vet.getId()).getLastName()).isEqualTo("Vet");
        assertThat(vetRepository.findAll()).extracting(Vet::getId).contains(vet.getId());

        vet.setLastName("UpdatedVet");
        vetRepository.save(vet);
        entityManager.flush();
        assertThat(vetRepository.findById(vet.getId()).getLastName()).isEqualTo("UpdatedVet");
        vetRepository.delete(vet);
        entityManager.flush();
        assertThat(vetRepository.findById(vet.getId())).isNull();

        Vet detachedVet = new Vet();
        detachedVet.setFirstName("Detached");
        detachedVet.setLastName("Vet");
        vetRepository.save(detachedVet);
        entityManager.flush();
        Integer detachedId = detachedVet.getId();
        entityManager.clear();
        Vet loaded = vetRepository.findById(detachedId);
        entityManager.clear();
        vetRepository.delete(loaded);
        entityManager.flush();
        assertThat(entityManager.find(Vet.class, detachedId)).isNull();
    }

    private Owner createOwner(String lastName) {
        Owner owner = new Owner();
        owner.setFirstName("Jpa");
        owner.setLastName(lastName);
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        return owner;
    }

    private Pet createPet(Owner owner, PetType petType, String name) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(petType);
        pet.setOwner(owner);
        return pet;
    }

    private Visit createVisit(Pet pet, String description) {
        Visit visit = new Visit();
        visit.setPet(pet);
        visit.setDate(LocalDate.of(2024, 5, 6));
        visit.setDescription(description);
        return visit;
    }
}

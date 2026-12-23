package org.springframework.samples.petclinic;

import java.util.Collection;
import java.time.LocalDate;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.samples.petclinic.service.UserService;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

abstract class AbstractRepositoryIntegrationTests {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PetTypeRepository petTypeRepository;

    @Test
    void shouldLoadOwnerWithNestedPetsAndVisits() {
        Owner owner = clinicService.findOwnerById(6);

        assertThat(owner.getLastName()).isEqualTo("Coleman");
        Pet pet = owner.getPet("Samantha");
        assertThat(pet).isNotNull();
        assertThat(pet.getType().getName()).isEqualTo("cat");
        assertThat(pet.getVisits())
            .extracting(Visit::getDescription)
            .containsExactly("spayed", "rabies shot");

        Owner ownerByLastName = clinicService.findOwnerByLastName("Coleman").iterator().next();
        assertThat(ownerByLastName.getPet("Samantha").getVisits())
            .extracting(Visit::getDescription)
            .containsExactly("spayed", "rabies shot");
        Owner pagedOwner = clinicService.findOwners("Coleman", PageRequest.of(0, 1)).getContent().get(0);
        assertThat(pagedOwner.getPet("Samantha").getVisits()).hasSize(2);
        Owner ownerFromCollection = clinicService.findAllOwners().stream()
            .filter(candidate -> candidate.getId().equals(6))
            .findFirst()
            .orElseThrow();
        assertThat(ownerFromCollection.getPet("Samantha").getVisits()).hasSize(2);
    }

    @Test
    void shouldReturnEmptyResultsForUnknownOwnerPrefix() {
        assertThat(clinicService.findOwnerByLastName("NoSuchOwnerPrefix")).isEmpty();
    }

    @Test
    void shouldReturnExpectedOwnerPages() {
        Page<Owner> firstPage = clinicService.findOwners("Davis", PageRequest.of(0, 1));
        Page<Owner> secondPage = clinicService.findOwners("Davis", PageRequest.of(1, 1));
        Page<Owner> allOwners = clinicService.findOwners(null, PageRequest.of(0, 5));
        Page<Owner> remainingOwners = clinicService.findOwners(null, PageRequest.of(1, 5));

        assertThat(firstPage.getTotalElements()).isEqualTo(2);
        assertThat(firstPage.getContent()).hasSize(1);
        assertThat(secondPage.getContent()).hasSize(1);
        assertThat(firstPage.getContent().get(0).getId())
            .isNotEqualTo(secondPage.getContent().get(0).getId());
        assertThat(allOwners.getTotalElements()).isEqualTo(10);
        Owner coleman = remainingOwners.getContent().stream()
            .filter(owner -> owner.getId().equals(6))
            .findFirst()
            .orElseThrow();
        assertThat(coleman.getPet("Samantha").getVisits())
            .extracting(Visit::getDescription)
            .containsExactly("spayed", "rabies shot");
    }

    @Test
    void shouldInsertUpdateAndDeleteOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Integration");
        owner.setLastName("RepositoryLifecycle");
        owner.setAddress("1 Test Street");
        owner.setCity("Testville");
        owner.setTelephone("1234567890");

        clinicService.saveOwner(owner);
        assertThat(owner.getId()).isNotNull();
        assertThat(clinicService.findOwnerById(owner.getId()).getTelephone()).isEqualTo("1234567890");

        owner.setTelephone("0987654321");
        clinicService.saveOwner(owner);
        assertThat(clinicService.findOwnerById(owner.getId()).getTelephone()).isEqualTo("0987654321");

        clinicService.deleteOwner(owner);
        assertThat(clinicService.findOwnerByLastName("RepositoryLifecycle")).isEmpty();
    }

    @Test
    void shouldFindPetVisitsByPetId() {
        Collection<Visit> visits = clinicService.findVisitsByPetId(7);

        assertThat(visits)
            .extracting(Visit::getDescription)
            .containsExactlyInAnyOrder("rabies shot", "spayed");
        assertThat(visits).allSatisfy(visit -> assertThat(visit.getPet().getId()).isEqualTo(7));
    }

    @Test
    void shouldReadRepositoryCollectionsAndSpecialtySelection() {
        assertThat(clinicService.findAllOwners()).hasSize(10);
        assertThat(clinicService.findAllPets()).extracting(Pet::getName).contains("Leo");
        assertThat(clinicService.findAllPets()).allSatisfy(pet -> {
            assertThat(pet.getOwner()).isNotNull();
            assertThat(pet.getType()).isNotNull();
        });
        assertThat(clinicService.findAllVisits())
            .extracting(Visit::getDescription)
            .contains("rabies shot");
        assertThat(clinicService.findAllVets()).extracting(Vet::getLastName).contains("Carter");
        assertThat(clinicService.findVets()).extracting(Vet::getLastName).contains("Carter");
        Vet leary = clinicService.findAllVets().stream()
            .filter(vet -> vet.getLastName().equals("Leary"))
            .findFirst()
            .orElseThrow();
        assertThat(leary.getSpecialties()).extracting(Specialty::getName).contains("radiology");
        assertThat(clinicService.findAllPetTypes()).hasSize(6);
        assertThat(clinicService.findPetTypes()).hasSize(6);
        assertThat(petTypeRepository.findByName("cat").getName()).isEqualTo("cat");
        assertThat(clinicService.findAllSpecialties()).hasSize(3);
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("radiology", "dentistry")))
            .extracting(Specialty::getName)
            .containsExactlyInAnyOrder("radiology", "dentistry");
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("unknown-specialty"))).isEmpty();
    }

    @Test
    void shouldRoundTripPetAndItsRelations() {
        Pet pet = new Pet();
        pet.setName("RepositoryPetLifecycle");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(clinicService.findPetTypeById(1));
        pet.setOwner(clinicService.findOwnerById(1));

        clinicService.savePet(pet);
        assertThat(pet.getId()).isNotNull();
        Pet inserted = clinicService.findPetById(pet.getId());
        assertThat(inserted.getOwner().getLastName()).isEqualTo("Franklin");
        assertThat(inserted.getType().getName()).isEqualTo("cat");

        inserted.setName("RepositoryPetUpdated");
        clinicService.savePet(inserted);
        assertThat(clinicService.findPetById(pet.getId()).getName()).isEqualTo("RepositoryPetUpdated");

        clinicService.deletePet(inserted);
        assertThat(clinicService.findPetById(pet.getId())).isNull();
    }

    @Test
    void shouldInsertUpdateAndDeletePetType() {
        PetType petType = new PetType();
        petType.setName("RepositoryTypeLifecycle");

        clinicService.savePetType(petType);
        assertThat(petType.getId()).isNotNull();
        assertThat(clinicService.findPetTypeById(petType.getId()).getName()).isEqualTo("RepositoryTypeLifecycle");

        petType.setName("RepositoryTypeUpdated");
        clinicService.savePetType(petType);
        assertThat(clinicService.findPetTypeById(petType.getId()).getName()).isEqualTo("RepositoryTypeUpdated");

        clinicService.deletePetType(petType);
        assertThat(clinicService.findAllPetTypes())
            .extracting(PetType::getName)
            .doesNotContain("RepositoryTypeUpdated");
    }

    @Test
    void shouldInsertUpdateAndDeleteSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("RepositorySpecialtyLifecycle");

        clinicService.saveSpecialty(specialty);
        assertThat(specialty.getId()).isNotNull();
        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName())
            .isEqualTo("RepositorySpecialtyLifecycle");

        specialty.setName("RepositorySpecialtyUpdated");
        clinicService.saveSpecialty(specialty);
        assertThat(clinicService.findSpecialtyById(specialty.getId()).getName())
            .isEqualTo("RepositorySpecialtyUpdated");

        clinicService.deleteSpecialty(specialty);
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("RepositorySpecialtyUpdated"))).isEmpty();
    }

    @Test
    void shouldInsertUpdateAndDeleteVetWithSpecialties() {
        Vet vet = new Vet();
        vet.setFirstName("Integration");
        vet.setLastName("RepositoryVetLifecycle");
        vet.addSpecialty(clinicService.findSpecialtyById(1));

        clinicService.saveVet(vet);
        assertThat(vet.getId()).isNotNull();
        Vet inserted = clinicService.findVetById(vet.getId());
        assertThat(inserted.getSpecialties()).extracting(Specialty::getName).containsExactly("radiology");

        inserted.setLastName("RepositoryVetUpdated");
        inserted.clearSpecialties();
        inserted.addSpecialty(clinicService.findSpecialtyById(2));
        clinicService.saveVet(inserted);
        Vet updated = clinicService.findVetById(vet.getId());
        assertThat(updated.getLastName()).isEqualTo("RepositoryVetUpdated");
        assertThat(updated.getSpecialties()).extracting(Specialty::getName).containsExactly("surgery");

        clinicService.deleteVet(updated);
        assertThat(clinicService.findAllVets()).extracting(Vet::getLastName)
            .doesNotContain("RepositoryVetUpdated");
    }

    @Test
    void shouldInsertAndUpdateVisit() {
        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2021, 5, 6));
        visit.setDescription("RepositoryVisitLifecycle");
        visit.setPet(clinicService.findPetById(1));

        clinicService.saveVisit(visit);
        assertThat(visit.getId()).isNotNull();
        assertThat(clinicService.findVisitById(visit.getId()).getDescription())
            .isEqualTo("RepositoryVisitLifecycle");
        Visit inserted = clinicService.findVisitById(visit.getId());
        assertThat(inserted.getId()).isEqualTo(visit.getId());
        assertThat(inserted.getDate()).isEqualTo(LocalDate.of(2021, 5, 6));
        assertThat(inserted.getPet().getId()).isEqualTo(1);
        assertThat(inserted.getPet().getType().getName()).isEqualTo("cat");
        assertThat(inserted.getPet().getOwner().getLastName()).isEqualTo("Franklin");

        visit.setDescription("RepositoryVisitUpdated");
        clinicService.saveVisit(visit);
        assertThat(clinicService.findVisitById(visit.getId()).getDescription())
            .isEqualTo("RepositoryVisitUpdated");

    }

    @Test
    void shouldPersistUserAndNormalizeRole() {
        User user = new User();
        user.setUsername("repo-user");
        user.setPassword("test-password");
        user.setEnabled(true);
        user.addRole("TEST");

        userService.saveUser(user);

        assertThat(user.getRoles()).extracting(Role::getName).containsExactly("ROLE_TEST");
        assertThat(jdbcTemplate.queryForObject(
            "SELECT role FROM roles WHERE username = ?", String.class, user.getUsername()))
            .isEqualTo("ROLE_TEST");
    }

    @ParameterizedTest
    @NullSource
    @EmptySource
    void shouldRejectUsersWithoutRoles(Set<Role> roles) {
        User user = new User();
        user.setUsername("invalid-user");
        user.setPassword("test-password");
        user.setEnabled(true);
        user.setRoles(roles);

        assertThat(org.assertj.core.api.Assertions.catchThrowable(() -> userService.saveUser(user)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("User must have at least a role set!");
    }
}

package org.springframework.samples.petclinic.repository.jdbc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.data.domain.PageRequest;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.ApplicationContext;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,jdbc",
    "spring.datasource.url=jdbc:h2:mem:petclinic_jdbc;DB_CLOSE_DELAY=-1"
})
class JdbcRepositorySpikeTest {

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private ApplicationContext applicationContext;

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
    void shouldPersistAndReadOwnerUsingInMemoryDatabase() {
        Owner owner = new Owner();
        owner.setFirstName("Spike");
        owner.setLastName("Repository");
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");

        ownerRepository.save(owner);
        try {
            Owner savedOwner = ownerRepository.findById(owner.getId());

            assertThat(savedOwner.getFirstName()).isEqualTo("Spike");
            assertThat(savedOwner.getLastName()).isEqualTo("Repository");
            savedOwner.setCity("Updated City");
            ownerRepository.save(savedOwner);
            assertThat(ownerRepository.findById(owner.getId()).getCity()).isEqualTo("Updated City");
        } finally {
            ownerRepository.delete(owner);
        }
    }

    @Test
    void shouldCreateApplicationAndSecurityConfigurationBeans() {
        assertThat(applicationContext.getBean(SecurityFilterChain.class)).isNotNull();
        assertThat(applicationContext.getBean(OwnerRepository.class)).isInstanceOf(JdbcOwnerRepositoryImpl.class);
    }

    @Test
    void shouldSearchAndPageOwnersWithTheirPetsAndVisits() {
        var matches = ownerRepository.findByLastName("Coleman");
        assertThat(matches).singleElement().satisfies(owner -> {
            assertThat(owner.getPets()).extracting(Pet::getName).containsExactlyInAnyOrder("Samantha", "Max");
            assertThat(owner.getPets().stream().mapToInt(pet -> pet.getVisits().size()).sum()).isEqualTo(4);
        });
        var pagedMatches = ownerRepository.findByLastName("Coleman", PageRequest.of(0, 1));
        assertThat(pagedMatches.getContent()).singleElement().satisfies(owner -> {
            assertThat(owner.getPets()).extracting(Pet::getName).containsExactlyInAnyOrder("Samantha", "Max");
            assertThat(owner.getPets().stream().mapToInt(pet -> pet.getVisits().size()).sum()).isEqualTo(4);
        });

        var page = ownerRepository.findByLastName("Davis", PageRequest.of(0, 1));
        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getContent()).hasSize(1);
        assertThat(ownerRepository.findByLastName("NoMatchingOwner")).isEmpty();
        var allOwners = ownerRepository.findAll();
        assertThat(allOwners).hasSizeGreaterThan(1);
        assertThat(allOwners).filteredOn(owner -> "Coleman".equals(owner.getLastName()))
            .singleElement().satisfies(owner ->
                assertThat(owner.getPets().stream().mapToInt(pet -> pet.getVisits().size()).sum()).isEqualTo(4));
        var allOwnersPage = ownerRepository.findAll(PageRequest.of(0, 100));
        assertThat(allOwnersPage.getContent()).hasSizeGreaterThan(1);
        assertThat(allOwnersPage.getContent()).filteredOn(owner -> "Coleman".equals(owner.getLastName()))
            .singleElement().satisfies(owner ->
                assertThat(owner.getPets().stream().mapToInt(pet -> pet.getVisits().size()).sum()).isEqualTo(4));

        assertThatThrownBy(() -> ownerRepository.findById(Integer.MAX_VALUE))
            .isInstanceOf(ObjectRetrievalFailureException.class);
        assertThat(ownerRepository.findByLastName("NoMatchingOwner", PageRequest.of(0, 3)).getTotalElements())
            .isZero();
    }

    @Test
    void shouldPersistPetAndVisitsAndCascadeDeletePetVisits() {
        assertThat(petRepository.findPetTypes()).isNotEmpty();
        Owner owner = createOwner("JdbcPetOwner");
        ownerRepository.save(owner);
        Pet pet = new Pet();
        pet.setName("JdbcPet");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(petTypeRepository.findAll().iterator().next());
        pet.setOwner(owner);
        petRepository.save(pet);

        try {
            Pet savedPet = petRepository.findById(pet.getId());
            assertThat(savedPet.getName()).isEqualTo("JdbcPet");
            assertThat(savedPet.getType().getId()).isEqualTo(pet.getType().getId());
            assertThat(savedPet).isInstanceOf(JdbcPet.class);
            assertThat(((JdbcPet) savedPet).getOwnerId()).isEqualTo(owner.getId());
            assertThatThrownBy(() -> petRepository.findById(Integer.MAX_VALUE))
                .isInstanceOf(ObjectRetrievalFailureException.class);

            savedPet.setName("UpdatedJdbcPet");
            petRepository.save(savedPet);
            assertThat(petRepository.findAll()).anySatisfy(found -> {
                assertThat(found.getName()).isEqualTo("UpdatedJdbcPet");
                assertThat(found.getType().getId()).isEqualTo(pet.getType().getId());
                assertThat(found.getOwner().getId()).isEqualTo(owner.getId());
            });

            Visit firstVisit = createVisit(savedPet, "First visit");
            Visit secondVisit = createVisit(savedPet, "Second visit");
            visitRepository.save(firstVisit);
            visitRepository.save(secondVisit);

            Visit loadedVisit = visitRepository.findById(firstVisit.getId());
            assertThat(loadedVisit.getId()).isEqualTo(firstVisit.getId());
            assertThat(loadedVisit.getDate()).isEqualTo(firstVisit.getDate());
            assertThat(loadedVisit.getDescription()).isEqualTo("First visit");
            assertThat(loadedVisit.getPet().getId()).isEqualTo(pet.getId());
            assertThat(loadedVisit.getPet().getType().getId()).isEqualTo(pet.getType().getId());
            assertThat(loadedVisit.getPet().getOwner().getId()).isEqualTo(owner.getId());
            assertThatThrownBy(() -> visitRepository.findById(Integer.MAX_VALUE))
                .isInstanceOf(ObjectRetrievalFailureException.class);
            assertThat(visitRepository.findByPetId(pet.getId())).allSatisfy(visit -> {
                assertThat(visit.getId()).isNotNull();
                assertThat(visit.getDate()).isEqualTo(firstVisit.getDate());
                assertThat(visit.getPet().getId()).isEqualTo(pet.getId());
            });
            assertThat(visitRepository.findByPetId(pet.getId())).extracting(Visit::getDescription)
                .containsExactlyInAnyOrder("First visit", "Second visit");
            assertThat(visitRepository.findAll()).anySatisfy(visit -> {
                assertThat(visit.getId()).isNotNull();
                assertThat(visit.getDate()).isEqualTo(firstVisit.getDate());
            });

            firstVisit.setDescription("Updated visit");
            visitRepository.save(firstVisit);
            assertThat(visitRepository.findById(firstVisit.getId()).getDescription()).isEqualTo("Updated visit");
            visitRepository.delete(firstVisit);

            Pet petWithVisits = petRepository.findById(pet.getId());
            petRepository.delete(petWithVisits);
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM visits WHERE pet_id = ?", Integer.class, pet.getId())).isZero();
        } finally {
            jdbcTemplate.update("DELETE FROM visits WHERE pet_id = ?", pet.getId());
            jdbcTemplate.update("DELETE FROM pets WHERE id = ?", pet.getId());
            ownerRepository.delete(owner);
        }
    }

    @Test
    void shouldPersistAndDeletePetTypesAndSpecialties() {
        PetType petType = new PetType();
        petType.setName("JdbcTestType");
        petTypeRepository.save(petType);
        try {
            assertThat(petTypeRepository.findById(petType.getId()).getName()).isEqualTo("JdbcTestType");
            assertThat(petTypeRepository.findByName("JdbcTestType").getId()).isEqualTo(petType.getId());
            assertThatThrownBy(() -> petTypeRepository.findByName("MissingJdbcTestType"))
                .isInstanceOf(ObjectRetrievalFailureException.class);
            assertThat(petTypeRepository.findAll()).extracting(PetType::getName).contains("JdbcTestType");
            petType.setName("UpdatedJdbcTestType");
            petTypeRepository.save(petType);
            assertThat(petTypeRepository.findById(petType.getId()).getName()).isEqualTo("UpdatedJdbcTestType");
            petTypeRepository.delete(petType);
            assertThatThrownBy(() -> petTypeRepository.findById(petType.getId()))
                .isInstanceOf(ObjectRetrievalFailureException.class);
        } finally {
            jdbcTemplate.update("DELETE FROM types WHERE id = ?", petType.getId());
        }

        Specialty specialty = new Specialty();
        specialty.setName("JdbcTestSpecialty");
        specialtyRepository.save(specialty);
        try {
            assertThat(specialtyRepository.findById(specialty.getId()).getName()).isEqualTo("JdbcTestSpecialty");
            assertThatThrownBy(() -> specialtyRepository.findById(Integer.MAX_VALUE))
                .isInstanceOf(ObjectRetrievalFailureException.class);
            assertThat(specialtyRepository.findAll()).extracting(Specialty::getName).contains("JdbcTestSpecialty");
            assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("JdbcTestSpecialty")))
                .extracting(Specialty::getId).containsExactly(specialty.getId());
            assertThat(specialtyRepository.findSpecialtiesByNameIn(Set.of("UnknownJdbcSpecialty"))).isEmpty();
            specialty.setName("UpdatedJdbcTestSpecialty");
            specialtyRepository.save(specialty);
            assertThat(specialtyRepository.findById(specialty.getId()).getName()).isEqualTo("UpdatedJdbcTestSpecialty");
            specialtyRepository.delete(specialty);
            assertThatThrownBy(() -> specialtyRepository.findById(specialty.getId()))
                .isInstanceOf(ObjectRetrievalFailureException.class);
        } finally {
            jdbcTemplate.update("DELETE FROM vet_specialties WHERE specialty_id = ?", specialty.getId());
            jdbcTemplate.update("DELETE FROM specialties WHERE id = ?", specialty.getId());
        }
    }

    @Test
    void shouldPersistUserRolesAndVetSpecialties() {
        User user = new User();
        user.setUsername("jdbc-test-user");
        user.setPassword("encoded-password");
        user.setEnabled(true);
        Role initialRole = new Role();
        initialRole.setName("ROLE_JDBC_TEST");
        user.setRoles(Set.of(initialRole));

        try {
            userRepository.save(user);
            assertThat(jdbcTemplate.queryForObject(
                "SELECT password FROM users WHERE username = ?", String.class, user.getUsername()))
                .isEqualTo("encoded-password");
            assertThat(jdbcTemplate.queryForObject(
                "SELECT enabled FROM users WHERE username = ?", Boolean.class, user.getUsername())).isTrue();
            assertThat(jdbcTemplate.queryForObject(
                "SELECT role FROM roles WHERE username = ?", String.class, user.getUsername()))
                .isEqualTo("ROLE_JDBC_TEST");

            Role updatedRole = new Role();
            updatedRole.setName("ROLE_JDBC_UPDATED");
            user.setRoles(Set.of(updatedRole));
            user.setPassword("updated-password");
            userRepository.save(user);
            assertThat(jdbcTemplate.queryForObject(
                "SELECT password FROM users WHERE username = ?", String.class, user.getUsername()))
                .isEqualTo("updated-password");
            assertThat(jdbcTemplate.queryForObject(
                "SELECT role FROM roles WHERE username = ?", String.class, user.getUsername()))
                .isEqualTo("ROLE_JDBC_UPDATED");

            Role unnamedRole = new Role();
            user.setRoles(Set.of(unnamedRole));
            userRepository.save(user);
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM roles WHERE username = ?", Integer.class, user.getUsername())).isZero();
        } finally {
            jdbcTemplate.update("DELETE FROM users WHERE username = ?", user.getUsername());
        }

        Specialty specialty = new Specialty();
        specialty.setName("JdbcVetSpecialty");
        specialtyRepository.save(specialty);
        Vet vet = new Vet();
        vet.setFirstName("Jdbc");
        vet.setLastName("Vet");
        vet.addSpecialty(specialty);
        vetRepository.save(vet);
        Specialty updatedSpecialty = new Specialty();
        updatedSpecialty.setName("JdbcVetUpdatedSpecialty");
        specialtyRepository.save(updatedSpecialty);
        try {
            assertThat(vetRepository.findById(vet.getId()).getSpecialties())
                .extracting(Specialty::getName).containsExactly("JdbcVetSpecialty");
            assertThatThrownBy(() -> vetRepository.findById(Integer.MAX_VALUE))
                .isInstanceOf(ObjectRetrievalFailureException.class);
            assertThat(vetRepository.findAll()).filteredOn(found -> "Jdbc".equals(found.getFirstName()))
                .singleElement().satisfies(found -> {
                    assertThat(found.getLastName()).isEqualTo("Vet");
                    assertThat(found.getSpecialties()).extracting(Specialty::getName)
                        .containsExactly("JdbcVetSpecialty");
                });

            vet.setLastName("UpdatedVet");
            vet.setSpecialties(java.util.List.of(updatedSpecialty));
            vetRepository.save(vet);
            assertThat(vetRepository.findById(vet.getId()).getLastName()).isEqualTo("UpdatedVet");
            assertThat(vetRepository.findById(vet.getId()).getSpecialties()).extracting(Specialty::getName)
                .containsExactly("JdbcVetUpdatedSpecialty");
            vetRepository.delete(vet);
            assertThatThrownBy(() -> vetRepository.findById(vet.getId()))
                .isInstanceOf(ObjectRetrievalFailureException.class);
        } finally {
            jdbcTemplate.update("DELETE FROM vet_specialties WHERE vet_id = ?", vet.getId());
            jdbcTemplate.update("DELETE FROM vets WHERE id = ?", vet.getId());
            jdbcTemplate.update("DELETE FROM specialties WHERE id = ?", specialty.getId());
            jdbcTemplate.update("DELETE FROM specialties WHERE id = ?", updatedSpecialty.getId());
        }

        Vet vetWithoutSavedSpecialty = new Vet();
        vetWithoutSavedSpecialty.setFirstName("Pending");
        vetWithoutSavedSpecialty.setLastName("Specialty");
        Specialty pendingSpecialty = new Specialty();
        pendingSpecialty.setName("NotPersisted");
        vetWithoutSavedSpecialty.addSpecialty(pendingSpecialty);
        vetRepository.save(vetWithoutSavedSpecialty);
        try {
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM vet_specialties WHERE vet_id = ?", Integer.class,
                vetWithoutSavedSpecialty.getId())).isZero();
        } finally {
            vetRepository.delete(vetWithoutSavedSpecialty);
        }
    }

    @Test
    void shouldCascadeDeleteOwnerPetsAndVisits() {
        Owner owner = createOwner("JdbcCascadeOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "JdbcCascadePet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Cascade visit");
        visitRepository.save(visit);

        try {
            Owner ownerWithRelations = ownerRepository.findById(owner.getId());
            ownerRepository.delete(ownerWithRelations);

            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM owners WHERE id = ?", Integer.class, owner.getId())).isZero();
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM pets WHERE id = ?", Integer.class, pet.getId())).isZero();
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM visits WHERE id = ?", Integer.class, visit.getId())).isZero();
        } finally {
            jdbcTemplate.update("DELETE FROM visits WHERE pet_id = ?", pet.getId());
            jdbcTemplate.update("DELETE FROM pets WHERE id = ?", pet.getId());
            jdbcTemplate.update("DELETE FROM owners WHERE id = ?", owner.getId());
        }
    }

    @Test
    void shouldCascadeDeletePetTypeRelations() {
        PetType petType = new PetType();
        petType.setName("JdbcCascadeType");
        petTypeRepository.save(petType);
        Owner owner = createOwner("JdbcTypeCascadeOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petType, "JdbcTypeCascadePet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Type cascade visit");
        visitRepository.save(visit);

        try {
            petTypeRepository.delete(petType);

            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM visits WHERE id = ?", Integer.class, visit.getId())).isZero();
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM pets WHERE id = ?", Integer.class, pet.getId())).isZero();
            assertThat(jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM types WHERE id = ?", Integer.class, petType.getId())).isZero();
        } finally {
            jdbcTemplate.update("DELETE FROM visits WHERE pet_id = ?", pet.getId());
            jdbcTemplate.update("DELETE FROM pets WHERE id = ?", pet.getId());
            jdbcTemplate.update("DELETE FROM owners WHERE id = ?", owner.getId());
            jdbcTemplate.update("DELETE FROM types WHERE id = ?", petType.getId());
        }
    }

    private Owner createOwner(String lastName) {
        Owner owner = new Owner();
        owner.setFirstName("Jdbc");
        owner.setLastName(lastName);
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        return owner;
    }

    private Visit createVisit(Pet pet, String description) {
        Visit visit = new Visit();
        visit.setPet(pet);
        visit.setDate(LocalDate.of(2024, 5, 6));
        visit.setDescription(description);
        return visit;
    }

    private Pet createPet(Owner owner, PetType petType, String name) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(petType);
        pet.setOwner(owner);
        return pet;
    }
}

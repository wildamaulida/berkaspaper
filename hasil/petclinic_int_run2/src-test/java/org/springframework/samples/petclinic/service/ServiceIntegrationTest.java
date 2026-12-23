package org.springframework.samples.petclinic.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-service;DB_CLOSE_DELAY=-1")
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class ServiceIntegrationTest {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void shouldRejectUsersWithoutRoles(boolean useNullRoles) {
        User user = new User();
        user.setUsername("invalid-service-user");
        user.setPassword("secret");
        user.setEnabled(true);
        user.setRoles(useNullRoles ? null : new HashSet<>());

        assertThrows(IllegalArgumentException.class, () -> userService.saveUser(user));
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE username = ?", Integer.class, user.getUsername()));
    }

    @Test
    void shouldPreservePrefixedRoleAndExistingUserBackReference() {
        User user = new User();
        user.setUsername("service-user");
        user.setPassword("secret");
        user.setEnabled(true);

        Role role = new Role();
        role.setName("ROLE_USER");
        role.setUser(user);
        user.setRoles(Set.of(role));

        userService.saveUser(user);

        assertEquals("ROLE_USER", role.getName());
        assertEquals(user, role.getUser());
        assertEquals(1, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ? AND role = ?",
            Integer.class, "service-user", "ROLE_USER"));
    }

    @Test
    void shouldSearchOwnersWithAndWithoutLastNameFilter() {
        assertEquals(2, clinicService.findOwners("Davis", PageRequest.of(0, 20)).getTotalElements());
        assertEquals(10, clinicService.findOwners(null, PageRequest.of(0, 20)).getTotalElements());
        assertEquals(2, clinicService.findOwnerByLastName("Davis").size());
        assertEquals(10, clinicService.findAllOwners().size());
    }

    @Test
    void shouldReturnNullForMissingDatabaseEntities() {
        assertNull(clinicService.findOwnerById(999));
        assertNull(clinicService.findPetById(999));
        assertNull(clinicService.findVisitById(999));
        assertNull(clinicService.findVetById(999));
        assertNull(clinicService.findPetTypeById(999));
        assertNull(clinicService.findSpecialtyById(999));
    }

    @Test
    void shouldReturnDatabaseBackedCollectionsAndPetVisits() {
        assertEquals(13, clinicService.findAllPets().size());
        assertEquals(4, clinicService.findAllVisits().size());
        assertEquals(6, clinicService.findAllPetTypes().size());
        assertEquals(6, clinicService.findPetTypes().size());
        assertEquals(6, clinicService.findAllVets().size());
        assertEquals(6, clinicService.findVets().size());
        assertEquals(3, clinicService.findAllSpecialties().size());
        assertEquals(2, clinicService.findVisitsByPetId(7).size());
        assertEquals(0, clinicService.findVisitsByPetId(13).size());
        assertNotNull(clinicService.findOwnerById(1));
    }

    @Test
    void shouldReplacePetTypeWithThePersistedReferenceBeforeSaving() {
        Pet pet = new Pet();
        pet.setName("Service pet");
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        Owner owner = clinicService.findOwnerById(1);
        pet.setOwner(owner);
        PetType suppliedType = new PetType();
        suppliedType.setId(2);
        suppliedType.setName("untrusted name");
        pet.setType(suppliedType);

        clinicService.savePet(pet);

        assertEquals("dog", pet.getType().getName());
        Pet savedPet = clinicService.findPetById(pet.getId());
        assertEquals("dog", savedPet.getType().getName());
        assertEquals(2, savedPet.getType().getId());
    }
}

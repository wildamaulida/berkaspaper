package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.samples.petclinic.service.UserService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-model;DB_CLOSE_DELAY=-1")
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class ModelIntegrationTest {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private UserService userService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldFindOwnerPetsByNameAndIgnoreNewPetsWhenRequested() {
        Owner owner = clinicService.findOwnerById(3);

        assertSame(owner.getPet("Rosy"), owner.getPet("rOsY"));
        assertEquals(3, owner.getPet(3).getId());
        assertNull(owner.getPet("not a pet"));

        Pet newPet = new Pet();
        newPet.setName("New Companion");
        owner.addPet(newPet);

        assertSame(owner, newPet.getOwner());
        assertSame(newPet, owner.getPet("new companion"));
        assertNull(owner.getPet("New Companion", true));
        assertEquals(List.of("Jewel", "New Companion", "Rosy"),
            owner.getPets().stream().map(Pet::getName).toList());
        assertThrows(UnsupportedOperationException.class, () -> owner.getPets().clear());
    }

    @Test
    void shouldIncludeStoredOwnerDetailsInItsDiagnosticRepresentation() {
        Owner owner = clinicService.findOwnerById(1);

        String summary = owner.toString();

        assertTrue(summary.contains("George"));
        assertTrue(summary.contains("Franklin"));
        assertTrue(summary.contains("110 W. Liberty St."));
        assertTrue(summary.contains("Madison"));
        assertEquals("6085551023", owner.getTelephone());
        assertEquals("cat", clinicService.findPetTypeById(1).toString());
    }

    @Test
    void shouldSortPetVisitsAndMaintainThePetAssociation() {
        Pet pet = clinicService.findPetById(7);
        List<Visit> initialVisits = pet.getVisits();

        assertEquals(2, initialVisits.size());
        assertTrue(initialVisits.get(0).getDate().isAfter(initialVisits.get(1).getDate()));

        Visit newVisit = new Visit();
        newVisit.setDate(LocalDate.of(2025, 1, 1));
        newVisit.setDescription("follow-up");
        pet.addVisit(newVisit);

        assertSame(pet, newVisit.getPet());
        assertSame(newVisit, pet.getVisits().get(0));
        assertThrows(UnsupportedOperationException.class, () -> pet.getVisits().clear());
    }

    @Test
    void shouldManageVetSpecialtiesAndReturnAnUnmodifiableSortedList() {
        Vet vet = clinicService.findVetById(3);

        assertEquals(2, vet.getNrOfSpecialties());
        assertEquals(List.of("dentistry", "surgery"),
            vet.getSpecialties().stream().map(Specialty::getName).toList());
        assertThrows(UnsupportedOperationException.class, () -> vet.getSpecialties().clear());

        Vet newVet = new Vet();
        assertEquals(0, newVet.getNrOfSpecialties());
        Specialty specialty = new Specialty();
        specialty.setName("radiology");
        newVet.addSpecialty(specialty);
        assertEquals(1, newVet.getNrOfSpecialties());
        assertFalse(newVet.getSpecialties().isEmpty());
        newVet.clearSpecialties();
        assertTrue(newVet.getSpecialties().isEmpty());
    }

    @Test
    void shouldAddUserRolesThroughTheUserService() {
        User user = new User();
        user.setUsername("model-user");
        user.setPassword("secret");
        user.setEnabled(true);
        user.addRole("ROLE_OWNER_ADMIN");
        user.addRole("ROLE_VET_ADMIN");

        Role role = user.getRoles().iterator().next();
        assertTrue(user.getRoles().stream().anyMatch(item -> item.getName().equals("ROLE_OWNER_ADMIN")));
        assertEquals(2, user.getRoles().size());
        assertNull(role.getUser());

        userService.saveUser(user);

        assertSame(user, role.getUser());
        assertEquals(1, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username = ? AND role = ?",
            Integer.class, "model-user", role.getName()));

        User disabledUser = new User();
        disabledUser.setEnabled(false);
        assertFalse(disabledUser.getEnabled());
    }
}

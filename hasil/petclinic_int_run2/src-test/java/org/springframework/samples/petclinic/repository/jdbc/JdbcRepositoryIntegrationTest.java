package org.springframework.samples.petclinic.repository.jdbc;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:petclinic_jdbc;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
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
    void shouldFindOwnersByPrefixAndPageResults() {
        Collection<Owner> matches = ownerRepository.findByLastName("Dav");
        Page<Owner> page = ownerRepository.findByLastName("Dav", PageRequest.of(0, 1));

        assertEquals(2, matches.size());
        Owner bettyDavis = matches.stream()
            .filter(owner -> "Betty".equals(owner.getFirstName()))
            .findFirst().orElseThrow();
        assertTrue(bettyDavis.getPets().stream().anyMatch(pet -> "Basil".equals(pet.getName())));
        assertEquals(2, page.getTotalElements());
        assertEquals(1, page.getNumberOfElements());
        assertTrue(ownerRepository.findByLastName("Nobody").isEmpty());
        Collection<Owner> owners = ownerRepository.findAll();
        assertEquals(10, owners.size());
        Owner ownerWithVisits = owners.stream()
            .filter(owner -> owner.getId().equals(6))
            .findFirst().orElseThrow();
        assertEquals(2, ownerWithVisits.getPets().stream()
            .filter(pet -> "Samantha".equals(pet.getName()))
            .findFirst().orElseThrow().getVisits().size());
        assertEquals(3, ownerRepository.findAll(PageRequest.of(0, 3)).getNumberOfElements());
    }

    @Test
    void shouldLoadOwnerPetVisitRelationshipsAndHandleMissingOwner() {
        Owner owner = ownerRepository.findById(6);

        assertEquals("Coleman", owner.getLastName());
        assertEquals(2, owner.getPets().size());
        assertEquals(2, owner.getPets().stream()
            .filter(pet -> "Samantha".equals(pet.getName()))
            .findFirst().orElseThrow().getVisits().size());
        assertThrows(ObjectRetrievalFailureException.class, () -> ownerRepository.findById(999));
    }

    @Test
    void shouldInsertUpdateAndDeleteOwnerWithPetAndVisitCascade() {
        Owner owner = newOwner("Ada", "Lovelace");
        ownerRepository.save(owner);
        assertTrue(owner.getId() > 0);
        assertEquals("Ada", ownerRepository.findById(owner.getId()).getFirstName());

        owner.setCity("Oxford");
        ownerRepository.save(owner);
        assertEquals("Oxford", ownerRepository.findById(owner.getId()).getCity());

        Owner ownerWithPets = ownerRepository.findById(6);
        List<Integer> petIds = ownerWithPets.getPets().stream().map(Pet::getId).toList();
        ownerRepository.delete(ownerWithPets);

        assertFalse(ownerRepository.findAll().stream()
            .anyMatch(existingOwner -> existingOwner.getId().equals(6)));
        assertFalse(petRepository.findAll().stream()
            .anyMatch(pet -> petIds.contains(pet.getId())));
        assertFalse(visitRepository.findAll().stream()
            .anyMatch(visit -> petIds.contains(visit.getPet().getId())));
    }

    @Test
    void shouldDeleteOwnerWithoutPets() {
        Owner owner = newOwner("No", "Pets");
        ownerRepository.save(owner);

        ownerRepository.delete(owner);

        assertFalse(ownerRepository.findAll().stream()
            .anyMatch(existingOwner -> existingOwner.getId().equals(owner.getId())));
    }

    @Test
    void shouldReadAndWritePetsWithTypesOwnersAndVisits() {
        Collection<Pet> pets = petRepository.findAll();
        Pet petWithVisits = petRepository.findById(8);

        assertEquals(13, pets.size());
        assertEquals("Basil", pets.stream().filter(pet -> pet.getId().equals(2)).findFirst().orElseThrow().getName());
        assertEquals("Betty", pets.stream().filter(pet -> pet.getId().equals(2)).findFirst().orElseThrow()
            .getOwner().getFirstName());
        assertEquals(2, petWithVisits.getVisits().size());
        assertEquals("bird", petRepository.findPetTypes().get(0).getName());
        assertThrows(ObjectRetrievalFailureException.class, () -> petRepository.findById(999));

        Pet pet = new Pet();
        pet.setName("Comet");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setOwner(ownerRepository.findById(1));
        pet.setType(petTypeRepository.findByName("dog"));
        petRepository.save(pet);
        assertTrue(pet.getId() > 0);
        assertEquals("Comet", petRepository.findById(pet.getId()).getName());

        pet.setName("Comet Updated");
        petRepository.save(pet);
        assertEquals("Comet Updated", petRepository.findById(pet.getId()).getName());

        petRepository.delete(pet);
        assertThrows(ObjectRetrievalFailureException.class, () -> petRepository.findById(pet.getId()));
    }

    @Test
    void shouldDeletePetAndItsVisits() {
        Pet pet = petRepository.findById(8);
        assertEquals(2, pet.getVisits().size());

        petRepository.delete(pet);

        assertThrows(ObjectRetrievalFailureException.class, () -> petRepository.findById(8));
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id=?", Integer.class, 8));
    }

    @Test
    void shouldReadWriteAndDeletePetTypesWithAndWithoutPets() {
        assertEquals("cat", petTypeRepository.findById(1).getName());
        assertEquals(6, petTypeRepository.findAll().size());
        assertThrows(ObjectRetrievalFailureException.class, () -> petTypeRepository.findById(999));
        assertThrows(ObjectRetrievalFailureException.class, () -> petTypeRepository.findByName("not-a-type"));

        PetType petType = new PetType();
        petType.setName("ferret");
        petTypeRepository.save(petType);
        assertTrue(petType.getId() > 0);
        petType.setName("ferret-updated");
        petTypeRepository.save(petType);
        assertEquals("ferret-updated", petTypeRepository.findById(petType.getId()).getName());
        petTypeRepository.delete(petType);
        assertThrows(ObjectRetrievalFailureException.class, () -> petTypeRepository.findById(petType.getId()));

        PetType cat = petTypeRepository.findByName("cat");
        List<Integer> catPetIds = petRepository.findAll().stream()
            .filter(existingPet -> existingPet.getType().getId().equals(cat.getId()))
            .map(Pet::getId)
            .toList();
        petTypeRepository.delete(cat);
        assertThrows(ObjectRetrievalFailureException.class, () -> petTypeRepository.findByName("cat"));
        assertFalse(petRepository.findAll().stream()
            .anyMatch(existingPet -> existingPet.getType().getId().equals(cat.getId())));
        assertTrue(catPetIds.stream().allMatch(petId -> jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visits WHERE pet_id=?", Integer.class, petId) == 0));
    }

    @Test
    void shouldReadWriteAndDeleteSpecialtiesAndVetLinks() {
        assertEquals("radiology", specialtyRepository.findById(1).getName());
        assertEquals(3, specialtyRepository.findAll().size());
        assertEquals(2, specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery", "dentistry")).size());
        assertTrue(specialtyRepository.findSpecialtiesByNameIn(Set.of("missing")).isEmpty());
        assertThrows(ObjectRetrievalFailureException.class, () -> specialtyRepository.findById(999));

        Specialty specialty = new Specialty();
        specialty.setName("ophthalmology");
        specialtyRepository.save(specialty);
        assertTrue(specialty.getId() > 0);
        specialty.setName("eye care");
        specialtyRepository.save(specialty);
        assertEquals("eye care", specialtyRepository.findById(specialty.getId()).getName());
        specialtyRepository.delete(specialty);

        Specialty linkedSpecialty = specialtyRepository.findById(2);
        specialtyRepository.delete(linkedSpecialty);
        assertThrows(ObjectRetrievalFailureException.class, () -> specialtyRepository.findById(2));
        assertEquals(0, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM vet_specialties WHERE specialty_id=2", Integer.class));
    }

    @Test
    void shouldReadWriteAndDeleteVetsWithSpecialties() {
        Collection<Vet> vets = vetRepository.findAll();
        Vet vet = vetRepository.findById(3);

        assertEquals(6, vets.size());
        assertEquals(2, vets.stream()
            .filter(existingVet -> existingVet.getId().equals(3))
            .findFirst().orElseThrow().getSpecialties().size());
        assertEquals(2, vet.getSpecialties().size());
        assertThrows(ObjectRetrievalFailureException.class, () -> vetRepository.findById(999));

        Vet newVet = new Vet();
        newVet.setFirstName("Grace");
        newVet.setLastName("Hopper");
        Specialty surgery = specialtyRepository.findById(2);
        Specialty unsavedSpecialty = new Specialty();
        unsavedSpecialty.setName("not-persisted");
        newVet.addSpecialty(surgery);
        newVet.addSpecialty(unsavedSpecialty);
        vetRepository.save(newVet);
        assertTrue(newVet.getId() > 0);
        assertEquals(1, vetRepository.findById(newVet.getId()).getSpecialties().size());

        newVet.setLastName("Murray Hopper");
        newVet.clearSpecialties();
        vetRepository.save(newVet);
        assertEquals("Murray Hopper", vetRepository.findById(newVet.getId()).getLastName());
        assertTrue(vetRepository.findById(newVet.getId()).getSpecialties().isEmpty());

        vetRepository.delete(newVet);
        assertThrows(ObjectRetrievalFailureException.class, () -> vetRepository.findById(newVet.getId()));
    }

    @Test
    void shouldReadWriteAndDeleteVisitsIncludingEmptyAndMissingPetCases() {
        List<Visit> visits = visitRepository.findByPetId(8);
        Visit visit = visitRepository.findById(1);

        assertEquals(2, visits.size());
        assertTrue(visits.stream().allMatch(existingVisit -> existingVisit.getPet().getId().equals(8)));
        assertEquals("rabies shot", visit.getDescription());
        assertEquals("Samantha", visit.getPet().getName());
        assertEquals(6, visit.getPet().getOwner().getId());
        assertEquals("cat", visit.getPet().getType().getName());
        assertEquals(4, visitRepository.findAll().size());
        assertTrue(visitRepository.findByPetId(1).isEmpty());
        assertThrows(EmptyResultDataAccessException.class, () -> visitRepository.findByPetId(999));
        assertThrows(ObjectRetrievalFailureException.class, () -> visitRepository.findById(999));

        Visit newVisit = new Visit();
        newVisit.setDate(LocalDate.of(2024, 3, 4));
        newVisit.setDescription("annual check");
        newVisit.setPet(petRepository.findById(7));
        visitRepository.save(newVisit);
        assertTrue(newVisit.getId() > 0);
        assertEquals("annual check", visitRepository.findById(newVisit.getId()).getDescription());

        newVisit.setDescription("follow-up");
        visitRepository.save(newVisit);
        assertEquals("follow-up", visitRepository.findById(newVisit.getId()).getDescription());
        visitRepository.delete(newVisit);
        assertThrows(ObjectRetrievalFailureException.class, () -> visitRepository.findById(newVisit.getId()));
    }

    @Test
    void shouldInsertAndUpdateUsersAndReplaceRoles() {
        User user = new User();
        user.setUsername("jdbc-user");
        user.setPassword("raw-password");
        user.setEnabled(true);
        user.addRole("ROLE_OWNER_ADMIN");
        userRepository.save(user);

        assertEquals("raw-password", jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username=?", String.class, "jdbc-user"));
        assertEquals(1, jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM roles WHERE username=?", Integer.class, "jdbc-user"));

        user.setPassword("updated-password");
        user.setRoles(Set.of(role("ROLE_VET_ADMIN"), role(null)));
        userRepository.save(user);

        assertEquals("updated-password", jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username=?", String.class, "jdbc-user"));
        assertEquals(List.of("ROLE_VET_ADMIN"), jdbcTemplate.queryForList(
            "SELECT role FROM roles WHERE username=? ORDER BY role", String.class, "jdbc-user"));
    }

    private Owner newOwner(String firstName, String lastName) {
        Owner owner = new Owner();
        owner.setFirstName(firstName);
        owner.setLastName(lastName);
        owner.setAddress("1 Test Street");
        owner.setCity("Test City");
        owner.setTelephone("1234567890");
        return owner;
    }

    private Role role(String name) {
        Role role = new Role();
        role.setName(name);
        return role;
    }
}

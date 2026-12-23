package org.springframework.samples.petclinic.repository.jpa;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.EmptyResultDataAccessException;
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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:petclinic_jpa;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
@ActiveProfiles({"h2", "jpa"})
@Transactional
class JpaRepositoryIntegrationTest {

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

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void shouldFindOwnersByPrefixAndPageResults() {
        Collection<Owner> matches = ownerRepository.findByLastName("Dav");
        Page<Owner> page = ownerRepository.findByLastName("Dav", PageRequest.of(0, 1));

        assertEquals(2, matches.size());
        assertEquals(2, page.getTotalElements());
        assertEquals(1, page.getNumberOfElements());
        assertEquals(10, ownerRepository.findAll().size());
        assertEquals(3, ownerRepository.findAll(PageRequest.of(0, 3)).getNumberOfElements());
        assertTrue(ownerRepository.findByLastName("Nobody").isEmpty());
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        Owner owner = newOwner("Ada", "Lovelace");
        ownerRepository.save(owner);
        assertTrue(owner.getId() > 0);
        assertEquals("Ada", ownerRepository.findById(owner.getId()).getFirstName());

        owner.setCity("Oxford");
        ownerRepository.save(owner);
        assertEquals("Oxford", ownerRepository.findById(owner.getId()).getCity());
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteOwnerWithPetsAndVisits() {
        Owner ownerWithPets = ownerRepository.findById(6);
        ownerRepository.delete(ownerWithPets);
        entityManager.flush();
        entityManager.clear();
        assertNull(ownerRepository.findById(6));
    }

    @Test
    void shouldDeleteOwnerWithoutPets() {
        Owner ownerWithoutPets = newOwner("No", "Pets");
        ownerRepository.save(ownerWithoutPets);
        ownerRepository.delete(ownerWithoutPets);
        entityManager.flush();
        entityManager.clear();
        assertThrows(EmptyResultDataAccessException.class,
            () -> ownerRepository.findById(ownerWithoutPets.getId()));
    }

    @Test
    void shouldDeleteDetachedOwnerWithoutPets() {
        Owner owner = newOwner("Detached", "Owner");
        ownerRepository.save(owner);
        entityManager.flush();
        Integer ownerId = owner.getId();
        entityManager.clear();

        Owner detachedOwner = newOwner("Detached", "Owner");
        detachedOwner.setId(ownerId);
        ownerRepository.delete(detachedOwner);
        entityManager.flush();
        entityManager.clear();

        assertThrows(EmptyResultDataAccessException.class, () -> ownerRepository.findById(ownerId));
    }

    @Test
    void shouldReturnNoResultForMissingOwner() {
        assertThrows(EmptyResultDataAccessException.class, () -> ownerRepository.findById(999));
    }

    @Test
    void shouldReadAndWritePetsAndTypes() {
        Collection<Pet> pets = petRepository.findAll();
        Pet petWithVisits = petRepository.findById(8);

        assertEquals(13, pets.size());
        assertEquals("Max", petWithVisits.getName());
        assertEquals(2, petWithVisits.getVisits().size());
        assertEquals("bird", petRepository.findPetTypes().get(0).getName());
        assertNull(petRepository.findById(999));

        Pet pet = new Pet();
        pet.setName("Comet");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setOwner(ownerRepository.findById(1));
        pet.setType(petTypeRepository.findById(2));
        petRepository.save(pet);
        assertTrue(pet.getId() > 0);

        pet.setName("Comet Updated");
        petRepository.save(pet);
        assertEquals("Comet Updated", petRepository.findById(pet.getId()).getName());

        petRepository.delete(pet);
        assertNull(petRepository.findById(pet.getId()));
    }

    @Test
    void shouldDeletePetWithVisitsAndPetFromDetachedReference() {
        Pet petWithVisits = petRepository.findById(8);
        assertEquals(2, petWithVisits.getVisits().size());
        petRepository.delete(petWithVisits);
        entityManager.clear();
        assertNull(petRepository.findById(8));
        assertTrue(visitRepository.findByPetId(8).isEmpty());

        Pet detachedReference = new Pet();
        detachedReference.setId(7);
        petRepository.delete(detachedReference);
        entityManager.clear();
        assertNull(petRepository.findById(7));
        assertTrue(visitRepository.findByPetId(7).isEmpty());
    }

    @Test
    void shouldReadWriteAndDeletePetTypesWithRelatedRows() {
        assertEquals("cat", petTypeRepository.findById(1).getName());
        assertEquals(6, petTypeRepository.findAll().size());
        assertEquals(1, petTypeRepository.findByName("cat").getId());
        assertThrows(EmptyResultDataAccessException.class, () -> petTypeRepository.findByName("missing"));

        PetType petType = new PetType();
        petType.setName("ferret");
        petTypeRepository.save(petType);
        assertTrue(petType.getId() > 0);
        petType.setName("ferret-updated");
        petTypeRepository.save(petType);
        assertEquals("ferret-updated", petTypeRepository.findById(petType.getId()).getName());
        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();
        assertNull(petTypeRepository.findById(petType.getId()));

        PetType cat = petTypeRepository.findById(1);
        petTypeRepository.delete(cat);
        entityManager.clear();
        assertNull(petTypeRepository.findById(1));
        assertFalse(petRepository.findAll().stream()
            .anyMatch(pet -> pet.getType().getId().equals(1)));
    }

    @Test
    void shouldDeleteDetachedPetTypeWithoutPets() {
        PetType petType = petTypeRepository.findById(6);
        entityManager.detach(petType);

        petTypeRepository.delete(petType);
        entityManager.flush();
        entityManager.clear();

        assertNull(petTypeRepository.findById(6));
    }

    @Test
    void shouldReadAndWriteSpecialties() {
        assertEquals("radiology", specialtyRepository.findById(1).getName());
        assertEquals(3, specialtyRepository.findAll().size());
        assertEquals(2, specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery", "dentistry")).size());
        assertTrue(specialtyRepository.findSpecialtiesByNameIn(Set.of("missing")).isEmpty());
        assertNull(specialtyRepository.findById(999));

        Specialty specialty = new Specialty();
        specialty.setName("ophthalmology");
        specialtyRepository.save(specialty);
        assertTrue(specialty.getId() > 0);
        specialty.setName("eye care");
        specialtyRepository.save(specialty);
        assertEquals("eye care", specialtyRepository.findById(specialty.getId()).getName());
        specialtyRepository.delete(specialty);
    }

    @Test
    void shouldDeleteLinkedSpecialtyAndItsVetLinks() {
        Specialty linkedSpecialty = specialtyRepository.findById(2);
        specialtyRepository.delete(linkedSpecialty);
        entityManager.flush();
        entityManager.clear();
        assertNull(specialtyRepository.findById(2));
    }

    @Test
    void shouldDeleteDetachedSpecialtyAndItsLinks() {
        Specialty specialty = new Specialty();
        specialty.setName("detached specialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        Integer specialtyId = specialty.getId();
        entityManager.clear();
        Specialty detachedSpecialty = specialtyRepository.findById(specialtyId);
        entityManager.detach(detachedSpecialty);

        specialtyRepository.delete(detachedSpecialty);
        entityManager.flush();
        entityManager.clear();

        assertNull(specialtyRepository.findById(specialtyId));
    }

    @Test
    void shouldDeleteDetachedLinkedSpecialtyAndItsLinks() {
        Specialty specialty = specialtyRepository.findById(3);
        entityManager.detach(specialty);

        specialtyRepository.delete(specialty);
        entityManager.flush();
        entityManager.clear();

        assertNull(specialtyRepository.findById(3));
    }

    @Test
    void shouldInsertAndUpdateUserUsingEntityExistence() {
        User user = new User();
        user.setUsername("jpa-user");
        user.setPassword("initial-password");
        user.setEnabled(true);
        Role role = new Role();
        role.setName("ROLE_OWNER_ADMIN");
        role.setUser(user);
        user.setRoles(Set.of(role));
        userRepository.save(user);
        entityManager.flush();
        assertEquals("initial-password", entityManager.find(User.class, "jpa-user").getPassword());

        User existing = entityManager.find(User.class, "jpa-user");
        existing.setPassword("changed-password");
        userRepository.save(existing);
        entityManager.flush();
        entityManager.clear();

        assertEquals("changed-password", entityManager.find(User.class, "jpa-user").getPassword());
    }

    @Test
    void shouldReadWriteAndDeleteVetsWithSpecialties() {
        Collection<Vet> vets = vetRepository.findAll();
        Vet existingVet = vetRepository.findById(3);

        assertEquals(6, vets.size());
        assertEquals(2, existingVet.getSpecialties().size());
        assertNull(vetRepository.findById(999));

        Vet vet = new Vet();
        vet.setFirstName("Grace");
        vet.setLastName("Hopper");
        vet.addSpecialty(specialtyRepository.findById(2));
        vetRepository.save(vet);
        assertTrue(vet.getId() > 0);
        vet.setLastName("Murray Hopper");
        vet.clearSpecialties();
        vetRepository.save(vet);
        assertEquals("Murray Hopper", vetRepository.findById(vet.getId()).getLastName());
        assertTrue(vetRepository.findById(vet.getId()).getSpecialties().isEmpty());

        vetRepository.delete(vet);
        entityManager.flush();
        entityManager.clear();
        assertNull(vetRepository.findById(vet.getId()));
    }

    @Test
    void shouldDeleteDetachedVetWithoutSpecialties() {
        Vet vet = new Vet();
        vet.setFirstName("Detached");
        vet.setLastName("Vet");
        vetRepository.save(vet);
        entityManager.flush();
        Integer vetId = vet.getId();
        entityManager.clear();

        Vet detachedVet = new Vet();
        detachedVet.setId(vetId);
        detachedVet.setFirstName("Detached");
        detachedVet.setLastName("Vet");
        vetRepository.delete(detachedVet);
        entityManager.flush();
        entityManager.clear();

        assertNull(vetRepository.findById(vetId));
    }

    @Test
    void shouldReadWriteAndDeleteVisits() {
        List<Visit> petVisits = visitRepository.findByPetId(8);

        assertEquals(2, petVisits.size());
        assertEquals("rabies shot", visitRepository.findById(1).getDescription());
        assertEquals(4, visitRepository.findAll().size());
        assertTrue(visitRepository.findByPetId(1).isEmpty());
        assertNull(visitRepository.findById(999));

        Visit visit = new Visit();
        visit.setDate(LocalDate.of(2024, 3, 4));
        visit.setDescription("annual check");
        visit.setPet(petRepository.findById(7));
        visitRepository.save(visit);
        assertTrue(visit.getId() > 0);
        visit.setDescription("follow-up");
        visitRepository.save(visit);
        assertEquals("follow-up", visitRepository.findById(visit.getId()).getDescription());
        visitRepository.delete(visit);
        entityManager.flush();
        entityManager.clear();
        assertNull(visitRepository.findById(visit.getId()));
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedVisit() {
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();
        entityManager.detach(visit);

        visitRepository.delete(visit);
        entityManager.flush();
        entityManager.clear();

        assertNull(visitRepository.findById(visitId));
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteVisitFromDetachedReference() {
        Visit visitReference = new Visit();
        visitReference.setId(1);
        visitReference.setDate(LocalDate.of(2013, 1, 1));
        visitReference.setDescription("rabies shot");
        Pet petReference = new Pet();
        petReference.setId(7);
        visitReference.setPet(petReference);

        visitRepository.delete(visitReference);
        entityManager.flush();
        entityManager.clear();

        assertNull(visitRepository.findById(1));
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
}

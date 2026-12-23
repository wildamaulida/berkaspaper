package org.springframework.samples.petclinic.repository.springdatajpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.samples.petclinic.repository.VisitRepository;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:petclinic_springdata;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
@ActiveProfiles({"h2", "spring-data-jpa"})
@Transactional
class SpringDataJpaRepositoryIntegrationTest {

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private PetTypeRepository petTypeRepository;

    @Autowired
    private SpecialtyRepository specialtyRepository;

    @Autowired
    private VisitRepository visitRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void shouldFindOwnersByLastNamePrefixAndReturnPageMetadata() {
        Page<Owner> owners = ownerRepository.findByLastName("Dav", PageRequest.of(0, 1, Sort.by("id")));

        assertEquals(2, owners.getTotalElements());
        assertEquals(1, owners.getNumberOfElements());
        assertEquals("Davis", owners.getContent().get(0).getLastName());
    }

    @Test
    void shouldInsertAndUpdateOwner() {
        Owner owner = new Owner();
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("12 Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        ownerRepository.save(owner);
        assertTrue(owner.getId() > 0);
        assertEquals("Ada", ownerRepository.findById(owner.getId()).getFirstName());

        owner.setCity("Oxford");
        ownerRepository.save(owner);

        assertEquals("Oxford", ownerRepository.findById(owner.getId()).getCity());
    }

    @Test
    void shouldDeletePetAndItsVisits() {
        Pet pet = petRepository.findById(7);
        assertEquals(2, pet.getVisits().size());

        petRepository.delete(pet);

        assertNull(petRepository.findById(7));
        assertTrue(visitRepository.findByPetId(7).isEmpty());
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedPetAndItsVisits() {
        Pet pet = petRepository.findById(7);
        entityManager.detach(pet);

        petRepository.delete(pet);
        entityManager.clear();

        assertNull(petRepository.findById(7));
        assertTrue(visitRepository.findByPetId(7).isEmpty());
    }

    @Test
    void shouldDeletePetFromDetachedReference() {
        Pet petReference = new Pet();
        petReference.setId(7);

        petRepository.delete(petReference);
        entityManager.clear();

        assertNull(petRepository.findById(7));
        assertTrue(visitRepository.findByPetId(7).isEmpty());
    }

    @Test
    void shouldDeletePetTypeAndItsPetsAndVisits() {
        PetType petType = petTypeRepository.findByName("cat");
        assertEquals("cat", petType.getName());
        assertTrue(petRepository.findAll().stream()
            .anyMatch(pet -> pet.getType().getId().equals(petType.getId())));

        petTypeRepository.delete(petType);
        entityManager.clear();

        assertNull(petTypeRepository.findById(petType.getId()));
        assertFalse(petRepository.findAll().stream()
            .anyMatch(pet -> pet.getType().getId().equals(petType.getId())));
    }

    @Test
    void shouldDeleteDetachedPetTypeWithoutPets() {
        PetType petType = petTypeRepository.findByName("hamster");
        Integer petTypeId = petType.getId();
        entityManager.detach(petType);

        petTypeRepository.delete(petType);
        entityManager.clear();

        assertNull(petTypeRepository.findById(petTypeId));
        assertFalse(petRepository.findAll().stream()
            .anyMatch(pet -> pet.getType().getId().equals(petTypeId)));
    }

    @Test
    void shouldDeleteSpecialtyAndItsVetLinks() {
        Specialty specialty = specialtyRepository.findSpecialtiesByNameIn(java.util.Set.of("surgery")).get(0);
        Integer specialtyId = specialty.getId();

        specialtyRepository.delete(specialty);

        assertNull(specialtyRepository.findById(specialtyId));
        assertTrue(specialtyRepository.findSpecialtiesByNameIn(java.util.Set.of("surgery")).isEmpty());
    }

    @Test
    void shouldDeleteDetachedSpecialtyAndItsVetLinks() {
        Specialty specialty = specialtyRepository.findSpecialtiesByNameIn(java.util.Set.of("dentistry")).get(0);
        Integer specialtyId = specialty.getId();
        entityManager.detach(specialty);

        specialtyRepository.delete(specialty);
        entityManager.clear();

        assertNull(specialtyRepository.findById(specialtyId));
        assertTrue(specialtyRepository.findSpecialtiesByNameIn(java.util.Set.of("dentistry")).isEmpty());
    }

    @Test
    void shouldDeleteVisitByIdAndUpdatePetVisitCollection() {
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();

        visitRepository.delete(visit);

        assertNull(visitRepository.findById(visitId));
        assertTrue(visitRepository.findByPetId(visit.getPet().getId()).stream()
            .noneMatch(remainingVisit -> remainingVisit.getId().equals(visitId)));
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteDetachedVisit() {
        Visit visit = visitRepository.findById(1);
        Integer visitId = visit.getId();
        Integer petId = visit.getPet().getId();
        entityManager.detach(visit);

        visitRepository.delete(visit);
        entityManager.clear();

        assertNull(visitRepository.findById(visitId));
        assertTrue(visitRepository.findByPetId(petId).stream()
            .noneMatch(remainingVisit -> remainingVisit.getId().equals(visitId)));
    }

    @Test
    void shouldDeleteVisitFromDetachedReference() {
        Visit visitReference = new Visit();
        visitReference.setId(1);

        visitRepository.delete(visitReference);
        entityManager.clear();

        assertNull(visitRepository.findById(1));
        assertTrue(visitRepository.findByPetId(7).stream()
            .noneMatch(visit -> visit.getId().equals(1)));
    }
}

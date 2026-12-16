package org.springframework.samples.petclinic.repository.springdatajpa;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:petclinic_springdata;DB_CLOSE_DELAY=-1"
})
@Transactional
class SpringDataRepositoryImplTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private SpringDataPetRepository petRepository;

    @Autowired
    private SpringDataPetTypeRepository petTypeRepository;

    @Autowired
    private SpringDataSpecialtyRepository specialtyRepository;

    @Autowired
    private SpringDataVisitRepository visitRepository;

    @Test
    void shouldDeleteDetachedPetAndCascadeVisits() {
        Owner owner = createOwner("SpringDataPetOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "SpringDataPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Spring Data visit");
        visitRepository.save(visit);
        entityManager.flush();
        Integer petId = pet.getId();
        entityManager.clear();

        Pet detachedPet = new Pet();
        detachedPet.setId(petId);
        petRepository.delete(detachedPet);
        entityManager.flush();

        assertThat(petRepository.findById(petId)).isNull();
        assertThat(visitRepository.findByPetId(petId)).isEmpty();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedPetAndCascadeVisits() {
        Owner owner = createOwner("SpringDataManagedPetOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "SpringDataManagedPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Managed Spring Data visit");
        visitRepository.save(visit);
        entityManager.flush();

        petRepository.delete(pet);
        entityManager.flush();

        assertThat(petRepository.findById(pet.getId())).isNull();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedPetWithoutVisits() {
        Owner owner = createOwner("SpringDataManagedPetWithoutVisitsOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "SpringDataManagedPetWithoutVisits");
        petRepository.save(pet);
        entityManager.flush();
        Integer petId = pet.getId();

        petRepository.delete(pet);
        entityManager.flush();
        entityManager.clear();

        assertThat(entityManager.find(Pet.class, petId)).isNull();
    }

    @Test
    void shouldDeletePetTypeWithPetsAndVisits() {
        PetType petType = new PetType();
        petType.setName("SpringDataCascadeType");
        petTypeRepository.save(petType);
        Owner owner = createOwner("SpringDataTypeOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petType, "SpringDataTypePet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Spring Data type visit");
        pet.addVisit(visit);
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
    void shouldDeleteDetachedPetTypeWithoutRelations() {
        PetType petType = new PetType();
        petType.setName("SpringDataDetachedType");
        petTypeRepository.save(petType);
        entityManager.flush();
        Integer petTypeId = petType.getId();
        entityManager.clear();

        PetType detachedPetType = new PetType();
        detachedPetType.setId(petTypeId);
        petTypeRepository.delete(detachedPetType);
        entityManager.flush();

        assertThat(entityManager.find(PetType.class, petTypeId)).isNull();
    }

    @Test
    void shouldDeleteDetachedVisitAndSpecialty() {
        Owner owner = createOwner("SpringDataVisitOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "SpringDataVisitPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Detached Spring Data visit");
        visitRepository.save(visit);
        Specialty specialty = new Specialty();
        specialty.setName("SpringDataSpecialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        Integer visitId = visit.getId();
        Integer specialtyId = specialty.getId();
        entityManager.clear();

        Visit detachedVisit = new Visit();
        detachedVisit.setId(visitId);
        visitRepository.delete(detachedVisit);
        Specialty detachedSpecialty = new Specialty();
        detachedSpecialty.setId(specialtyId);
        specialtyRepository.delete(detachedSpecialty);
        entityManager.flush();

        assertThat(entityManager.find(Visit.class, visitId)).isNull();
        assertThat(entityManager.find(Specialty.class, specialtyId)).isNull();
    }

    @Test
    @Tag("suspected-bug")
    void shouldDeleteManagedVisit() {
        Owner owner = createOwner("SpringDataManagedVisitOwner");
        ownerRepository.save(owner);
        Pet pet = createPet(owner, petTypeRepository.findAll().iterator().next(), "SpringDataManagedVisitPet");
        petRepository.save(pet);
        Visit visit = createVisit(pet, "Managed Spring Data visit");
        visitRepository.save(visit);
        entityManager.flush();

        Integer visitId = visit.getId();
        visitRepository.delete(visit);
        entityManager.flush();

        assertThat(entityManager.find(Visit.class, visitId)).isNull();
    }

    @Test
    void shouldDeleteManagedSpecialty() {
        Specialty specialty = new Specialty();
        specialty.setName("SpringDataManagedSpecialty");
        specialtyRepository.save(specialty);
        entityManager.flush();
        Integer specialtyId = specialty.getId();

        specialtyRepository.delete(specialty);
        entityManager.flush();

        assertThat(entityManager.find(Specialty.class, specialtyId)).isNull();
    }

    private Owner createOwner(String lastName) {
        Owner owner = new Owner();
        owner.setFirstName("Spring Data");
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

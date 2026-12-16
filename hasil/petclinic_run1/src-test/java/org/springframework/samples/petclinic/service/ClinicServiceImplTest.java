package org.springframework.samples.petclinic.service;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataRetrievalFailureException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.samples.petclinic.repository.VisitRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ClinicServiceImplTest {

    private PetRepository petRepository;
    private VetRepository vetRepository;
    private OwnerRepository ownerRepository;
    private VisitRepository visitRepository;
    private SpecialtyRepository specialtyRepository;
    private PetTypeRepository petTypeRepository;
    private ClinicServiceImpl service;

    @BeforeEach
    void setUp() {
        petRepository = mock(PetRepository.class);
        vetRepository = mock(VetRepository.class);
        ownerRepository = mock(OwnerRepository.class);
        visitRepository = mock(VisitRepository.class);
        specialtyRepository = mock(SpecialtyRepository.class);
        petTypeRepository = mock(PetTypeRepository.class);
        service = new ClinicServiceImpl(petRepository, vetRepository, ownerRepository, visitRepository,
            specialtyRepository, petTypeRepository);
    }

    @Test
    void shouldDelegatePetQueriesAndResolvePetTypeBeforeSaving() {
        // Arrange
        Pet pet = new Pet();
        PetType selectedType = petType(3, "cat");
        pet.setType(petType(3, "stale type"));
        when(petRepository.findAll()).thenReturn(List.of(pet));
        when(petRepository.findById(7)).thenReturn(pet);
        when(petRepository.findPetTypes()).thenReturn(List.of(selectedType));
        when(petTypeRepository.findById(3)).thenReturn(selectedType);

        // Act
        assertSame(pet, service.findPetById(7));
        assertEquals(List.of(pet), service.findAllPets());
        assertEquals(List.of(selectedType), service.findPetTypes());
        service.savePet(pet);
        service.deletePet(pet);

        // Assert
        assertSame(selectedType, pet.getType());
        verify(petRepository).findById(7);
        verify(petRepository).findAll();
        verify(petRepository).findPetTypes();
        verify(petTypeRepository).findById(3);
        verify(petRepository).save(pet);
        verify(petRepository).delete(pet);
    }

    @Test
    void shouldDelegateOwnerQueriesAndChoosePagedSearchByOptionalLastName() {
        // Arrange
        Owner owner = new Owner();
        Page<Owner> page = new PageImpl<>(List.of(owner));
        PageRequest pageable = PageRequest.of(0, 10);
        when(ownerRepository.findById(4)).thenReturn(owner);
        when(ownerRepository.findAll()).thenReturn(List.of(owner));
        when(ownerRepository.findAll(pageable)).thenReturn(page);
        when(ownerRepository.findByLastName("Smith", pageable)).thenReturn(page);
        when(ownerRepository.findByLastName("Smith")).thenReturn(List.of(owner));

        // Act
        assertSame(owner, service.findOwnerById(4));
        assertEquals(List.of(owner), service.findAllOwners());
        assertSame(page, service.findOwners(null, pageable));
        assertSame(page, service.findOwners("Smith", pageable));
        assertEquals(List.of(owner), service.findOwnerByLastName("Smith"));
        service.saveOwner(owner);
        service.deleteOwner(owner);

        // Assert
        verify(ownerRepository).findAll(pageable);
        verify(ownerRepository).findByLastName("Smith", pageable);
        verify(ownerRepository).findByLastName("Smith");
        verify(ownerRepository).save(owner);
        verify(ownerRepository).delete(owner);
    }

    @Test
    void shouldDelegateVetQueriesAndMutations() {
        // Arrange
        Vet vet = new Vet();
        when(vetRepository.findById(6)).thenReturn(vet);
        when(vetRepository.findAll()).thenReturn(List.of(vet));

        // Act
        assertSame(vet, service.findVetById(6));
        assertEquals(List.of(vet), service.findAllVets());
        assertEquals(List.of(vet), service.findVets());
        service.saveVet(vet);
        service.deleteVet(vet);

        // Assert
        verify(vetRepository).findById(6);
        verify(vetRepository, org.mockito.Mockito.times(2)).findAll();
        verify(vetRepository).save(vet);
        verify(vetRepository).delete(vet);
    }

    @Test
    void shouldDelegateVisitQueriesAndMutations() {
        // Arrange
        Visit visit = new Visit();
        when(visitRepository.findById(2)).thenReturn(visit);
        when(visitRepository.findAll()).thenReturn(List.of(visit));
        when(visitRepository.findByPetId(8)).thenReturn(List.of(visit));

        // Act
        assertSame(visit, service.findVisitById(2));
        assertEquals(List.of(visit), service.findAllVisits());
        assertEquals(List.of(visit), service.findVisitsByPetId(8));
        service.saveVisit(visit);
        service.deleteVisit(visit);

        // Assert
        verify(visitRepository).findById(2);
        verify(visitRepository).findAll();
        verify(visitRepository).findByPetId(8);
        verify(visitRepository).save(visit);
        verify(visitRepository).delete(visit);
    }

    @Test
    void shouldDelegatePetTypeAndSpecialtyQueriesAndMutations() {
        // Arrange
        PetType type = petType(3, "cat");
        Specialty specialty = specialty("dentistry");
        Set<String> names = Set.of("dentistry");
        when(petTypeRepository.findById(3)).thenReturn(type);
        when(petTypeRepository.findAll()).thenReturn(List.of(type));
        when(specialtyRepository.findById(5)).thenReturn(specialty);
        when(specialtyRepository.findAll()).thenReturn(List.of(specialty));
        when(specialtyRepository.findSpecialtiesByNameIn(names)).thenReturn(List.of(specialty));

        // Act
        assertSame(type, service.findPetTypeById(3));
        assertEquals(List.of(type), service.findAllPetTypes());
        assertSame(specialty, service.findSpecialtyById(5));
        assertEquals(List.of(specialty), service.findAllSpecialties());
        assertEquals(List.of(specialty), service.findSpecialtiesByNameIn(names));
        service.savePetType(type);
        service.deletePetType(type);
        service.saveSpecialty(specialty);
        service.deleteSpecialty(specialty);

        // Assert
        verify(petTypeRepository).findById(3);
        verify(petTypeRepository).findAll();
        verify(petTypeRepository).save(type);
        verify(petTypeRepository).delete(type);
        verify(specialtyRepository).findById(5);
        verify(specialtyRepository).findAll();
        verify(specialtyRepository).findSpecialtiesByNameIn(names);
        verify(specialtyRepository).save(specialty);
        verify(specialtyRepository).delete(specialty);
    }

    @Test
    void shouldReturnNullWhenRepositorySignalsEntityNotFound() {
        // Arrange
        when(petRepository.findById(404)).thenThrow(new ObjectRetrievalFailureException(Pet.class, 404));
        when(visitRepository.findById(405)).thenThrow(new EmptyResultDataAccessException(1));

        // Act and Assert
        assertNull(service.findPetById(404));
        assertNull(service.findVisitById(405));
    }

    @Test
    void shouldPropagateUnexpectedRepositoryFailures() {
        // Arrange
        DataRetrievalFailureException failure = new DataRetrievalFailureException("database unavailable");
        when(vetRepository.findById(500)).thenThrow(failure);

        // Act and Assert
        assertSame(failure, assertThrows(DataRetrievalFailureException.class, () -> service.findVetById(500)));
    }

    private PetType petType(int id, String name) {
        PetType type = new PetType();
        type.setId(id);
        type.setName(name);
        return type;
    }

    private Specialty specialty(String name) {
        Specialty specialty = new Specialty();
        specialty.setId(5);
        specialty.setName(name);
        return specialty;
    }
}

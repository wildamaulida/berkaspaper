package org.springframework.samples.petclinic.service;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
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
        this.petRepository = mock(PetRepository.class);
        this.vetRepository = mock(VetRepository.class);
        this.ownerRepository = mock(OwnerRepository.class);
        this.visitRepository = mock(VisitRepository.class);
        this.specialtyRepository = mock(SpecialtyRepository.class);
        this.petTypeRepository = mock(PetTypeRepository.class);
        this.service = new ClinicServiceImpl(this.petRepository, this.vetRepository, this.ownerRepository,
            this.visitRepository, this.specialtyRepository, this.petTypeRepository);
    }

    @Test
    void shouldForwardReadQueriesAndReturnRepositoryResults() {
        // Arrange
        Pet pet = new Pet();
        Vet vet = new Vet();
        Owner owner = new Owner();
        Visit visit = new Visit();
        PetType petType = new PetType();
        Specialty specialty = new Specialty();
        Collection<Pet> pets = List.of(pet);
        Collection<Vet> vets = List.of(vet);
        Collection<Owner> owners = List.of(owner);
        Collection<Visit> visits = List.of(visit);
        List<PetType> petTypes = List.of(petType);
        Collection<Specialty> specialties = List.of(specialty);
        List<Owner> matchingOwners = List.of(owner);
        List<Visit> petVisits = List.of(visit);
        List<Specialty> matchingSpecialties = List.of(specialty);
        Set<String> names = Set.of("Surgery");
        Pageable pageable = Pageable.ofSize(4);
        Page<Owner> page = new PageImpl<>(List.of(owner));
        when(this.petRepository.findAll()).thenReturn(pets);
        when(this.vetRepository.findAll()).thenReturn(vets);
        when(this.ownerRepository.findAll()).thenReturn(owners);
        when(this.visitRepository.findAll()).thenReturn(visits);
        when(this.petRepository.findPetTypes()).thenReturn(petTypes);
        when(this.petTypeRepository.findAll()).thenReturn(petTypes);
        when(this.specialtyRepository.findAll()).thenReturn(specialties);
        when(this.ownerRepository.findAll(pageable)).thenReturn(page);
        when(this.ownerRepository.findByLastName("Smith", pageable)).thenReturn(page);
        when(this.ownerRepository.findByLastName("Smith")).thenReturn(matchingOwners);
        when(this.visitRepository.findByPetId(7)).thenReturn(petVisits);
        when(this.specialtyRepository.findSpecialtiesByNameIn(names)).thenReturn(matchingSpecialties);
        when(this.ownerRepository.findById(1)).thenReturn(owner);
        when(this.petRepository.findById(2)).thenReturn(pet);
        when(this.vetRepository.findById(3)).thenReturn(vet);
        when(this.visitRepository.findById(4)).thenReturn(visit);
        when(this.petTypeRepository.findById(5)).thenReturn(petType);
        when(this.specialtyRepository.findById(6)).thenReturn(specialty);

        // Act and Assert
        assertSame(pets, this.service.findAllPets());
        assertSame(vets, this.service.findAllVets());
        assertSame(vets, this.service.findVets());
        assertSame(owners, this.service.findAllOwners());
        assertSame(visits, this.service.findAllVisits());
        assertSame(petTypes, this.service.findPetTypes());
        assertSame(petTypes, this.service.findAllPetTypes());
        assertSame(specialties, this.service.findAllSpecialties());
        assertSame(page, this.service.findOwners(null, pageable));
        assertSame(page, this.service.findOwners("Smith", pageable));
        assertSame(matchingOwners, this.service.findOwnerByLastName("Smith"));
        assertSame(petVisits, this.service.findVisitsByPetId(7));
        assertSame(matchingSpecialties, this.service.findSpecialtiesByNameIn(names));
        assertSame(owner, this.service.findOwnerById(1));
        assertSame(pet, this.service.findPetById(2));
        assertSame(vet, this.service.findVetById(3));
        assertSame(visit, this.service.findVisitById(4));
        assertSame(petType, this.service.findPetTypeById(5));
        assertSame(specialty, this.service.findSpecialtyById(6));
    }

    @Test
    void shouldForwardEntityWritesAndResolvePetTypeBeforeSavingPet() {
        // Arrange
        Owner owner = new Owner();
        Vet vet = new Vet();
        Visit visit = new Visit();
        PetType petType = new PetType();
        petType.setId(5);
        PetType unresolvedType = new PetType();
        unresolvedType.setId(5);
        Pet pet = new Pet();
        pet.setType(unresolvedType);
        Specialty specialty = new Specialty();
        when(this.petTypeRepository.findById(5)).thenReturn(petType);

        // Act
        this.service.saveOwner(owner);
        this.service.saveVet(vet);
        this.service.saveVisit(visit);
        this.service.savePet(pet);
        this.service.savePetType(petType);
        this.service.saveSpecialty(specialty);
        this.service.deleteOwner(owner);
        this.service.deleteVet(vet);
        this.service.deleteVisit(visit);
        this.service.deletePet(pet);
        this.service.deletePetType(petType);
        this.service.deleteSpecialty(specialty);

        // Assert
        assertSame(petType, pet.getType());
        verify(this.ownerRepository).save(owner);
        verify(this.vetRepository).save(vet);
        verify(this.visitRepository).save(visit);
        verify(this.petRepository).save(pet);
        verify(this.petTypeRepository).save(petType);
        verify(this.specialtyRepository).save(specialty);
        verify(this.ownerRepository).delete(owner);
        verify(this.vetRepository).delete(vet);
        verify(this.visitRepository).delete(visit);
        verify(this.petRepository).delete(pet);
        verify(this.petTypeRepository).delete(petType);
        verify(this.specialtyRepository).delete(specialty);
    }

    @Test
    void shouldReturnNullForMissingRecordsReportedByRepositoryImplementations() {
        // Arrange
        when(this.ownerRepository.findById(1))
            .thenThrow(new ObjectRetrievalFailureException(Owner.class, 1));
        when(this.petRepository.findById(2)).thenThrow(new EmptyResultDataAccessException(1));

        // Act and Assert
        assertNull(this.service.findOwnerById(1));
        assertNull(this.service.findPetById(2));
    }
}

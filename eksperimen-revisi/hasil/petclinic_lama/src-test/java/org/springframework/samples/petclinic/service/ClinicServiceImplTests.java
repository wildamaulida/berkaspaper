package org.springframework.samples.petclinic.service;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.repository.OwnerRepository;
import org.springframework.samples.petclinic.repository.PetRepository;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.samples.petclinic.repository.SpecialtyRepository;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.samples.petclinic.repository.VisitRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ClinicServiceImplTests {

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
        service = new ClinicServiceImpl(
            petRepository, vetRepository, ownerRepository, visitRepository,
            specialtyRepository, petTypeRepository);
    }

    @Test
    void findOwnersChoosesLastNameQueryOnlyWhenNameIsProvided() {
        PageRequest pageRequest = PageRequest.of(0, 10);
        Page<Owner> byName = new PageImpl<>(List.of(new Owner()));
        Page<Owner> all = new PageImpl<>(List.of(new Owner(), new Owner()));
        when(ownerRepository.findByLastName("Smith", pageRequest)).thenReturn(byName);
        when(ownerRepository.findAll(pageRequest)).thenReturn(all);

        assertThat(service.findOwners("Smith", pageRequest)).isSameAs(byName);
        assertThat(service.findOwners(null, pageRequest)).isSameAs(all);
        verify(ownerRepository).findByLastName("Smith", pageRequest);
        verify(ownerRepository).findAll(pageRequest);
    }

    @Test
    void findEntityReturnsNullForRepositoryNotFoundExceptions() {
        when(petRepository.findById(1)).thenThrow(new EmptyResultDataAccessException(1));
        when(petTypeRepository.findById(2)).thenThrow(new EmptyResultDataAccessException(1));

        assertThat(service.findPetById(1)).isNull();
        assertThat(service.findPetTypeById(2)).isNull();
    }

    @Test
    void savePetRefreshesTypeBeforeDelegating() {
        PetType storedType = new PetType();
        storedType.setId(5);
        Pet pet = new Pet();
        PetType submittedType = new PetType();
        submittedType.setId(5);
        pet.setType(submittedType);
        when(petTypeRepository.findById(5)).thenReturn(storedType);

        service.savePet(pet);

        assertThat(pet.getType()).isSameAs(storedType);
        verify(petRepository).save(pet);
    }

    @Test
    void serviceDelegatesCollectionsAndMutations() {
        Pet pet = new Pet();
        Specialty specialty = new Specialty();
        when(petRepository.findAll()).thenReturn(List.of(pet));
        when(specialtyRepository.findSpecialtiesByNameIn(Set.of("Surgery"))).thenReturn(List.of(specialty));

        assertThat(service.findAllPets()).containsExactly(pet);
        assertThat(service.findSpecialtiesByNameIn(Set.of("Surgery"))).containsExactly(specialty);
        service.deletePet(pet);
        service.saveSpecialty(specialty);
        service.deleteSpecialty(specialty);

        verify(petRepository).delete(pet);
        verify(specialtyRepository).save(specialty);
        verify(specialtyRepository).delete(specialty);
    }
}

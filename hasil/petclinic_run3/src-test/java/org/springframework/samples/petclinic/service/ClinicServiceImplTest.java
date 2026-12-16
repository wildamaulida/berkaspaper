package org.springframework.samples.petclinic.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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

@ExtendWith(MockitoExtension.class)
class ClinicServiceImplTest {

    @Mock
    private PetRepository petRepository;

    @Mock
    private VetRepository vetRepository;

    @Mock
    private OwnerRepository ownerRepository;

    @Mock
    private VisitRepository visitRepository;

    @Mock
    private SpecialtyRepository specialtyRepository;

    @Mock
    private PetTypeRepository petTypeRepository;

    @InjectMocks
    private ClinicServiceImpl clinicService;

    @Test
    void shouldReturnRepositoryResultsForClinicQueries() {
        List<Pet> pets = List.of(new Pet());
        List<PetType> petTypes = List.of(new PetType());
        List<Visit> visits = List.of(new Visit());
        List<Vet> vets = List.of(new Vet());
        List<Owner> owners = List.of(new Owner());
        List<Specialty> specialties = List.of(new Specialty());
        Pet pet = new Pet();
        when(petRepository.findAll()).thenReturn(pets);
        when(petRepository.findById(2)).thenReturn(pet);
        when(petRepository.findPetTypes()).thenReturn(petTypes);
        when(visitRepository.findById(3)).thenReturn(visits.get(0));
        when(visitRepository.findAll()).thenReturn(visits);
        when(visitRepository.findByPetId(8)).thenReturn(visits);
        when(vetRepository.findById(4)).thenReturn(vets.get(0));
        when(vetRepository.findAll()).thenReturn(vets);
        when(ownerRepository.findAll()).thenReturn(owners);
        when(ownerRepository.findById(5)).thenReturn(owners.get(0));
        when(ownerRepository.findByLastName("Miller")).thenReturn(owners);
        when(petTypeRepository.findById(6)).thenReturn(petTypes.get(0));
        when(petTypeRepository.findAll()).thenReturn(petTypes);
        when(specialtyRepository.findById(7)).thenReturn(specialties.get(0));
        when(specialtyRepository.findAll()).thenReturn(specialties);
        when(specialtyRepository.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(specialties);

        assertThat(clinicService.findAllPets()).isSameAs(pets);
        assertThat(clinicService.findPetById(2)).isSameAs(pet);
        assertThat(clinicService.findPetTypes()).isSameAs(petTypes);
        assertThat(clinicService.findVisitById(3)).isSameAs(visits.get(0));
        assertThat(clinicService.findAllVisits()).isSameAs(visits);
        assertThat(clinicService.findVisitsByPetId(8)).isSameAs(visits);
        assertThat(clinicService.findVetById(4)).isSameAs(vets.get(0));
        assertThat(clinicService.findVets()).isSameAs(vets);
        assertThat(clinicService.findAllVets()).isSameAs(vets);
        assertThat(clinicService.findAllOwners()).isSameAs(owners);
        assertThat(clinicService.findOwnerById(5)).isSameAs(owners.get(0));
        assertThat(clinicService.findOwnerByLastName("Miller")).isSameAs(owners);
        assertThat(clinicService.findPetTypeById(6)).isSameAs(petTypes.get(0));
        assertThat(clinicService.findAllPetTypes()).isSameAs(petTypes);
        assertThat(clinicService.findSpecialtyById(7)).isSameAs(specialties.get(0));
        assertThat(clinicService.findAllSpecialties()).isSameAs(specialties);
        assertThat(clinicService.findSpecialtiesByNameIn(Set.of("surgery"))).isSameAs(specialties);

        verify(petRepository).findAll();
        verify(visitRepository).findByPetId(8);
        verify(ownerRepository).findByLastName("Miller");
        verify(specialtyRepository).findSpecialtiesByNameIn(Set.of("surgery"));
    }

    @Test
    void shouldChooseOwnerRepositoryQueryBasedOnWhetherLastNameIsPresent() {
        PageRequest pageable = PageRequest.of(0, 5);
        Page<Owner> matchingOwners = new PageImpl<>(List.of(new Owner()), pageable, 1);
        Page<Owner> allOwners = new PageImpl<>(List.of(new Owner()), pageable, 1);
        when(ownerRepository.findByLastName("Miller", pageable)).thenReturn(matchingOwners);
        when(ownerRepository.findAll(pageable)).thenReturn(allOwners);

        assertThat(clinicService.findOwners("Miller", pageable)).isSameAs(matchingOwners);
        assertThat(clinicService.findOwners(null, pageable)).isSameAs(allOwners);

        verify(ownerRepository).findByLastName("Miller", pageable);
        verify(ownerRepository).findAll(pageable);
    }

    @Test
    void shouldResolvePetTypeBeforeSavingPet() {
        PetType petType = new PetType();
        petType.setId(11);
        PetType resolvedPetType = new PetType();
        resolvedPetType.setId(11);
        Pet pet = new Pet();
        pet.setType(petType);
        when(petTypeRepository.findById(11)).thenReturn(resolvedPetType);

        clinicService.savePet(pet);

        assertThat(pet.getType()).isSameAs(resolvedPetType);
        verify(petTypeRepository).findById(11);
        verify(petRepository).save(pet);
    }

    @Test
    void shouldDelegateClinicWritesToRepositories() {
        Pet pet = new Pet();
        Visit visit = new Visit();
        Vet vet = new Vet();
        Owner owner = new Owner();
        PetType petType = new PetType();
        Specialty specialty = new Specialty();

        clinicService.deletePet(pet);
        clinicService.saveVisit(visit);
        clinicService.deleteVisit(visit);
        clinicService.saveVet(vet);
        clinicService.deleteVet(vet);
        clinicService.saveOwner(owner);
        clinicService.deleteOwner(owner);
        clinicService.savePetType(petType);
        clinicService.deletePetType(petType);
        clinicService.saveSpecialty(specialty);
        clinicService.deleteSpecialty(specialty);

        verify(petRepository).delete(pet);
        verify(visitRepository).save(visit);
        verify(visitRepository).delete(visit);
        verify(vetRepository).save(vet);
        verify(vetRepository).delete(vet);
        verify(ownerRepository).save(owner);
        verify(ownerRepository).delete(owner);
        verify(petTypeRepository).save(petType);
        verify(petTypeRepository).delete(petType);
        verify(specialtyRepository).save(specialty);
        verify(specialtyRepository).delete(specialty);
    }

    @Test
    void shouldReturnNullForBothRepositoryNotFoundExceptions() {
        when(ownerRepository.findById(1)).thenThrow(new ObjectRetrievalFailureException(Owner.class, 1));
        when(petRepository.findById(2)).thenThrow(new EmptyResultDataAccessException(1));
        when(visitRepository.findById(3)).thenThrow(new ObjectRetrievalFailureException(Visit.class, 3));
        when(vetRepository.findById(4)).thenThrow(new EmptyResultDataAccessException(1));
        when(petTypeRepository.findById(5)).thenThrow(new ObjectRetrievalFailureException(PetType.class, 5));
        when(specialtyRepository.findById(6)).thenThrow(new EmptyResultDataAccessException(1));

        assertThat(clinicService.findOwnerById(1)).isNull();
        assertThat(clinicService.findPetById(2)).isNull();
        assertThat(clinicService.findVisitById(3)).isNull();
        assertThat(clinicService.findVetById(4)).isNull();
        assertThat(clinicService.findPetTypeById(5)).isNull();
        assertThat(clinicService.findSpecialtyById(6)).isNull();
    }
}

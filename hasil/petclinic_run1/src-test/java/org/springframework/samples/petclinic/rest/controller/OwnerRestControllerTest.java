package org.springframework.samples.petclinic.rest.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.OwnerMapper;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.OwnerPageDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.web.context.request.NativeWebRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OwnerRestControllerTest {

    private ClinicService clinicService;
    private OwnerMapper ownerMapper;
    private PetMapper petMapper;
    private VisitMapper visitMapper;
    private OwnerRestController controller;

    @BeforeEach
    void setUp() {
        clinicService = mock(ClinicService.class);
        ownerMapper = mock(OwnerMapper.class);
        petMapper = mock(PetMapper.class);
        visitMapper = mock(VisitMapper.class);
        controller = new OwnerRestController(clinicService, ownerMapper, petMapper, visitMapper);
    }

    @Test
    void shouldExposeNoNativeWebRequest() {
        // Arrange

        // Act
        Optional<NativeWebRequest> request = controller.getRequest();

        // Assert
        assertFalse(request.isPresent());
    }

    @Test
    void shouldListOwnersByLastName() {
        // Arrange
        Owner owner = owner(1);
        OwnerDto ownerDto = ownerDto(1);
        when(clinicService.findOwnerByLastName("Davis")).thenReturn(List.of(owner));
        when(ownerMapper.toOwnerDtoCollection(anyCollection())).thenReturn(List.of(ownerDto));

        // Act
        var response = controller.listOwners("Davis");

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(ownerDto), response.getBody());
        verify(clinicService).findOwnerByLastName("Davis");
        verify(clinicService, never()).findAllOwners();
    }

    @Test
    void shouldListAllOwnersWhenLastNameIsNull() {
        // Arrange
        Owner owner = owner(1);
        OwnerDto ownerDto = ownerDto(1);
        when(clinicService.findAllOwners()).thenReturn(List.of(owner));
        when(ownerMapper.toOwnerDtoCollection(anyCollection())).thenReturn(List.of(ownerDto));

        // Act
        var response = controller.listOwners(null);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(ownerDto), response.getBody());
        verify(clinicService).findAllOwners();
        verify(clinicService, never()).findOwnerByLastName(any());
    }

    @Test
    void shouldReturnNotFoundWhenNoOwnersMatch() {
        // Arrange
        when(clinicService.findOwnerByLastName("Missing")).thenReturn(List.of());

        // Act
        var response = controller.listOwners("Missing");

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(ownerMapper, never()).toOwnerDtoCollection(anyCollection());
    }

    @Test
    void shouldUseDefaultPageAndSizeWhenListingOwnerPage() {
        // Arrange
        Page<Owner> page = new PageImpl<>(List.of(owner(1)));
        OwnerPageDto pageDto = new OwnerPageDto();
        PageRequest defaultPage = PageRequest.of(0, 20, Sort.by("id"));
        when(clinicService.findOwners(null, defaultPage)).thenReturn(page);
        when(ownerMapper.toOwnerPageDto(page)).thenReturn(pageDto);

        // Act
        var response = controller.listOwnersPage(null, null, null);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(pageDto, response.getBody());
        verify(clinicService).findOwners(null, defaultPage);
    }

    @Test
    void shouldUseRequestedPageAndSizeWhenListingOwnerPage() {
        // Arrange
        Page<Owner> page = new PageImpl<>(List.of(owner(1)));
        PageRequest requestedPage = PageRequest.of(2, 5, Sort.by("id"));
        when(clinicService.findOwners("Davis", requestedPage)).thenReturn(page);

        // Act
        controller.listOwnersPage("Davis", 2, 5);

        // Assert
        verify(clinicService).findOwners("Davis", requestedPage);
    }

    @Test
    void shouldReturnOwnerWhenFound() {
        // Arrange
        Owner owner = owner(1);
        OwnerDto ownerDto = ownerDto(1);
        when(clinicService.findOwnerById(1)).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(ownerDto);

        // Act
        var response = controller.getOwner(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(ownerDto, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenOwnerDoesNotExist() {
        // Arrange
        when(clinicService.findOwnerById(404)).thenReturn(null);

        // Act
        var response = controller.getOwner(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(ownerMapper, never()).toOwnerDto(any(Owner.class));
    }

    @Test
    void shouldCreateOwnerAndReturnResourceLocation() {
        // Arrange
        OwnerFieldsDto fields = ownerFields();
        Owner owner = owner(17);
        OwnerDto ownerDto = ownerDto(17);
        when(ownerMapper.toOwner(fields)).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(ownerDto);

        // Act
        var response = controller.addOwner(fields);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(ownerDto, response.getBody());
        assertEquals("/api/owners/17", response.getHeaders().getLocation().getPath());
        verify(clinicService).saveOwner(owner);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingOwner() {
        // Arrange
        when(clinicService.findOwnerById(404)).thenReturn(null);

        // Act
        var response = controller.updateOwner(404, ownerFields());

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).saveOwner(any(Owner.class));
    }

    @Test
    void shouldUpdateExistingOwnerFields() {
        // Arrange
        Owner owner = owner(1);
        OwnerFieldsDto fields = ownerFields();
        OwnerDto ownerDto = ownerDto(1);
        when(clinicService.findOwnerById(1)).thenReturn(owner);
        when(ownerMapper.toOwnerDto(owner)).thenReturn(ownerDto);

        // Act
        var response = controller.updateOwner(1, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertSame(ownerDto, response.getBody());
        assertEquals("Updated", owner.getFirstName());
        assertEquals("Updated Street", owner.getAddress());
        assertEquals("Updated City", owner.getCity());
        assertEquals("1234567890", owner.getTelephone());
        verify(clinicService).saveOwner(owner);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingOwner() {
        // Arrange
        when(clinicService.findOwnerById(404)).thenReturn(null);

        // Act
        var response = controller.deleteOwner(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).deleteOwner(any(Owner.class));
    }

    @Test
    void shouldDeleteExistingOwner() {
        // Arrange
        Owner owner = owner(3);
        when(clinicService.findOwnerById(3)).thenReturn(owner);

        // Act
        var response = controller.deleteOwner(3);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clinicService).deleteOwner(owner);
    }

    @Test
    void shouldReturnNotFoundWhenAddingPetToMissingOwner() {
        // Arrange
        when(clinicService.findOwnerById(404)).thenReturn(null);

        // Act
        var response = controller.addPetToOwner(404, petFields());

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).savePet(any(Pet.class));
    }

    @Test
    void shouldCreatePetForExistingOwner() {
        // Arrange
        Owner owner = owner(3);
        Pet pet = pet(22);
        PetFieldsDto fields = petFields();
        PetDto petDto = new PetDto();
        when(clinicService.findOwnerById(3)).thenReturn(owner);
        when(petMapper.toPet(fields)).thenReturn(pet);
        when(petMapper.toPetDto(pet)).thenReturn(petDto);

        // Act
        var response = controller.addPetToOwner(3, fields);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(petDto, response.getBody());
        assertEquals("/api/pets/22", response.getHeaders().getLocation().getPath());
        assertSame(owner, pet.getOwner());
        assertEquals(3, pet.getOwner().getId());
        assertNull(pet.getType().getName());
        verify(clinicService).savePet(pet);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingPetForMissingOwner() {
        // Arrange
        when(clinicService.findOwnerById(404)).thenReturn(null);

        // Act
        var response = controller.updateOwnersPet(404, 10, petFields());

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).findPetById(10);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingPet() {
        // Arrange
        when(clinicService.findOwnerById(3)).thenReturn(owner(3));
        when(clinicService.findPetById(404)).thenReturn(null);

        // Act
        var response = controller.updateOwnersPet(3, 404, petFields());

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).savePet(any(Pet.class));
    }

    @Test
    void shouldUpdatePetForExistingOwner() {
        // Arrange
        Owner owner = owner(3);
        Pet pet = pet(8);
        PetFieldsDto fields = petFields();
        PetType petType = new PetType();
        when(clinicService.findOwnerById(3)).thenReturn(owner);
        when(clinicService.findPetById(8)).thenReturn(pet);
        when(petMapper.toPetType(any(PetTypeDto.class))).thenReturn(petType);

        // Act
        var response = controller.updateOwnersPet(3, 8, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertEquals(fields.getName(), pet.getName());
        assertEquals(fields.getBirthDate(), pet.getBirthDate());
        assertSame(petType, pet.getType());
        verify(clinicService).savePet(pet);
    }

    @Test
    void shouldCreateVisitForPetAndReturnResourceLocation() {
        // Arrange
        VisitFieldsDto fields = new VisitFieldsDto();
        Visit visit = new Visit();
        visit.setId(5);
        VisitDto visitDto = new VisitDto();
        when(visitMapper.toVisit(fields)).thenReturn(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(visitDto);

        // Act
        var response = controller.addVisitToOwner(3, 8, fields);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(visitDto, response.getBody());
        assertEquals("/api/visits/5", response.getHeaders().getLocation().getPath());
        assertEquals(8, visit.getPet().getId());
        verify(clinicService).saveVisit(visit);
    }

    @Test
    void shouldReturnNotFoundWhenGettingPetForMissingOwner() {
        // Arrange
        when(clinicService.findOwnerById(404)).thenReturn(null);

        // Act
        var response = controller.getOwnersPet(404, 7);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(petMapper, never()).toPetDto(any(Pet.class));
    }

    @Test
    void shouldReturnNotFoundWhenPetIsNotOwnedByOwner() {
        // Arrange
        when(clinicService.findOwnerById(3)).thenReturn(owner(3));

        // Act
        var response = controller.getOwnersPet(3, 404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(petMapper, never()).toPetDto(any(Pet.class));
    }

    @Test
    void shouldReturnPetBelongingToOwner() {
        // Arrange
        Owner owner = owner(3);
        Pet pet = pet(7);
        owner.addPet(pet);
        PetDto petDto = new PetDto();
        when(clinicService.findOwnerById(3)).thenReturn(owner);
        when(petMapper.toPetDto(pet)).thenReturn(petDto);

        // Act
        var response = controller.getOwnersPet(3, 7);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(petDto, response.getBody());
    }

    private Owner owner(int id) {
        Owner owner = new Owner();
        owner.setId(id);
        owner.setFirstName("Owner");
        owner.setLastName("Test");
        return owner;
    }

    private OwnerDto ownerDto(int id) {
        OwnerDto dto = new OwnerDto();
        dto.setId(id);
        return dto;
    }

    private OwnerFieldsDto ownerFields() {
        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setFirstName("Updated");
        fields.setLastName("Owner");
        fields.setAddress("Updated Street");
        fields.setCity("Updated City");
        fields.setTelephone("1234567890");
        return fields;
    }

    private Pet pet(int id) {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        PetType type = new PetType();
        type.setName("cat");
        pet.setType(type);
        return pet;
    }

    private PetFieldsDto petFields() {
        PetFieldsDto fields = new PetFieldsDto();
        fields.setName("Updated pet");
        fields.setBirthDate(LocalDate.of(2019, 3, 4));
        fields.setType(new PetTypeDto());
        return fields;
    }
}

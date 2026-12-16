package org.springframework.samples.petclinic.rest.controller;

import java.util.List;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.ArgumentMatchers.isNull;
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
        this.clinicService = mock(ClinicService.class);
        this.ownerMapper = mock(OwnerMapper.class);
        this.petMapper = mock(PetMapper.class);
        this.visitMapper = mock(VisitMapper.class);
        this.controller = new OwnerRestController(this.clinicService, this.ownerMapper, this.petMapper, this.visitMapper);
    }

    @Test
    void shouldListOwnersByLastNameAndReturnNotFoundForEmptyResult() {
        // Arrange
        when(this.clinicService.findOwnerByLastName("Smith")).thenReturn(List.of());

        // Act
        var response = this.controller.listOwners("Smith");

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(this.clinicService).findOwnerByLastName("Smith");
        verify(this.clinicService, never()).findAllOwners();
    }

    @Test
    void shouldListAllOwnersWhenLastNameIsAbsent() {
        // Arrange
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        when(this.clinicService.findAllOwners()).thenReturn(List.of(owner));
        when(this.ownerMapper.toOwnerDtoCollection(anyCollection())).thenReturn(List.of(dto));

        // Act
        var response = this.controller.listOwners(null);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody().get(0));
        verify(this.clinicService).findAllOwners();
    }

    @Test
    void shouldMapOwnerPageWithDefaultPagination() {
        // Arrange
        when(this.clinicService.findOwners(isNull(), any(Pageable.class))).thenReturn(new PageImpl<>(List.of()));
        OwnerPageDto pageDto = new OwnerPageDto();
        when(this.ownerMapper.toOwnerPageDto(any())).thenReturn(pageDto);

        // Act
        var response = this.controller.listOwnersPage(null, null, null);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(pageDto, response.getBody());
        verify(this.clinicService).findOwners(isNull(), any(Pageable.class));
    }

    @Test
    void shouldReturnOwnerOrNotFound() {
        // Arrange
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        when(this.clinicService.findOwnerById(2)).thenReturn(owner);
        when(this.ownerMapper.toOwnerDto(owner)).thenReturn(dto);

        // Act
        var found = this.controller.getOwner(2);
        when(this.clinicService.findOwnerById(9)).thenReturn(null);
        var missing = this.controller.getOwner(9);

        // Assert
        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
    }

    @Test
    void shouldCreateOwnerAndReturnResourceLocation() {
        // Arrange
        Owner owner = new Owner();
        owner.setId(5);
        OwnerDto dto = new OwnerDto();
        when(this.ownerMapper.toOwner(any(OwnerFieldsDto.class))).thenReturn(owner);
        when(this.ownerMapper.toOwnerDto(owner)).thenReturn(dto);

        // Act
        var response = this.controller.addOwner(new OwnerFieldsDto());

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("/api/owners/5", response.getHeaders().getLocation().toString());
        assertSame(dto, response.getBody());
        verify(this.clinicService).saveOwner(owner);
    }

    @Test
    void shouldUpdateExistingOwnerAndNotFoundForMissingOwner() {
        // Arrange
        Owner owner = new Owner();
        OwnerDto dto = new OwnerDto();
        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setAddress("New address");
        fields.setCity("New city");
        fields.setFirstName("Ada");
        fields.setLastName("Lovelace");
        fields.setTelephone("1234567890");
        when(this.clinicService.findOwnerById(1)).thenReturn(owner);
        when(this.ownerMapper.toOwnerDto(owner)).thenReturn(dto);
        when(this.clinicService.findOwnerById(9)).thenReturn(null);

        // Act
        var updated = this.controller.updateOwner(1, fields);
        var missing = this.controller.updateOwner(9, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, updated.getStatusCode());
        assertSame(dto, updated.getBody());
        assertEquals("New address", owner.getAddress());
        assertEquals("New city", owner.getCity());
        assertEquals("Ada", owner.getFirstName());
        assertEquals("Lovelace", owner.getLastName());
        assertEquals("1234567890", owner.getTelephone());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).saveOwner(owner);
    }

    @Test
    void shouldDeleteExistingOwnerOnly() {
        // Arrange
        Owner owner = new Owner();
        when(this.clinicService.findOwnerById(1)).thenReturn(owner);
        when(this.clinicService.findOwnerById(9)).thenReturn(null);

        // Act
        var deleted = this.controller.deleteOwner(1);
        var missing = this.controller.deleteOwner(9);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, deleted.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).deleteOwner(owner);
    }

    @Test
    void shouldCreatePetForExistingOwnerAndNotFoundForMissingOwner() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setId(12);
        pet.setType(new PetType());
        PetDto dto = new PetDto();
        when(this.clinicService.findOwnerById(3)).thenReturn(owner);
        when(this.clinicService.findOwnerById(9)).thenReturn(null);
        when(this.petMapper.toPet(any(PetFieldsDto.class))).thenReturn(pet);
        when(this.petMapper.toPetDto(pet)).thenReturn(dto);

        // Act
        var created = this.controller.addPetToOwner(3, new PetFieldsDto());
        var missing = this.controller.addPetToOwner(9, new PetFieldsDto());

        // Assert
        assertEquals(HttpStatus.CREATED, created.getStatusCode());
        assertEquals("/api/pets/12", created.getHeaders().getLocation().toString());
        assertSame(dto, created.getBody());
        assertNull(pet.getType().getName());
        assertEquals(3, owner.getId());
        assertSame(owner, pet.getOwner());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).savePet(pet);
    }

    @Test
    void shouldReturnPetForOwnerOrNotFound() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setId(7);
        owner.addPet(pet);
        PetDto dto = new PetDto();
        when(this.clinicService.findOwnerById(1)).thenReturn(owner);
        when(this.clinicService.findOwnerById(9)).thenReturn(null);
        when(this.petMapper.toPetDto(pet)).thenReturn(dto);

        // Act
        var found = this.controller.getOwnersPet(1, 7);
        var absentPet = this.controller.getOwnersPet(1, 8);
        var absentOwner = this.controller.getOwnersPet(9, 7);

        // Assert
        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, absentPet.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, absentOwner.getStatusCode());
    }

    @Test
    void shouldUpdateOwnersPetOnlyWhenOwnerAndPetExist() {
        // Arrange
        Owner owner = new Owner();
        Pet pet = new Pet();
        when(this.clinicService.findOwnerById(1)).thenReturn(owner);
        when(this.clinicService.findOwnerById(9)).thenReturn(null);
        when(this.clinicService.findPetById(2)).thenReturn(pet);
        when(this.clinicService.findPetById(8)).thenReturn(null);
        when(this.petMapper.toPetType(any())).thenReturn(new PetType());
        PetFieldsDto fields = new PetFieldsDto();
        fields.setName("Milo");
        fields.setBirthDate(LocalDate.of(2021, 5, 6));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(4);
        fields.setType(typeDto);
        PetType mappedType = new PetType();
        mappedType.setId(4);
        when(this.petMapper.toPetType(typeDto)).thenReturn(mappedType);

        // Act
        var updated = this.controller.updateOwnersPet(1, 2, fields);
        var missingPet = this.controller.updateOwnersPet(1, 8, fields);
        var missingOwner = this.controller.updateOwnersPet(9, 2, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, updated.getStatusCode());
        assertEquals("Milo", pet.getName());
        assertEquals(LocalDate.of(2021, 5, 6), pet.getBirthDate());
        assertSame(mappedType, pet.getType());
        assertEquals(HttpStatus.NOT_FOUND, missingPet.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, missingOwner.getStatusCode());
        verify(this.clinicService).savePet(pet);
    }

    @Test
    void shouldCreateVisitForOwnerPetAndReturnLocation() {
        // Arrange
        Visit visit = new Visit();
        visit.setId(4);
        VisitDto dto = new VisitDto();
        when(this.visitMapper.toVisit(any(VisitFieldsDto.class))).thenReturn(visit);
        when(this.visitMapper.toVisitDto(visit)).thenReturn(dto);

        // Act
        var response = this.controller.addVisitToOwner(1, 6, new VisitFieldsDto());

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("/api/visits/4", response.getHeaders().getLocation().toString());
        assertSame(dto, response.getBody());
        assertEquals(6, visit.getPet().getId());
        verify(this.clinicService).saveVisit(visit);
    }
}

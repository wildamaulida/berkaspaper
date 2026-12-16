package org.springframework.samples.petclinic.rest.controller;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.service.ClinicService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PetRestControllerTest {

    private ClinicService clinicService;
    private PetMapper petMapper;
    private PetRestController controller;

    @BeforeEach
    void setUp() {
        this.clinicService = mock(ClinicService.class);
        this.petMapper = mock(PetMapper.class);
        this.controller = new PetRestController(this.clinicService, this.petMapper);
    }

    @Test
    void shouldReturnPetOrNotFound() {
        // Arrange
        Pet pet = new Pet();
        PetDto dto = new PetDto();
        when(this.clinicService.findPetById(1)).thenReturn(pet);
        when(this.clinicService.findPetById(9)).thenReturn(null);
        when(this.petMapper.toPetDto(pet)).thenReturn(dto);

        // Act
        var found = this.controller.getPet(1);
        var missing = this.controller.getPet(9);

        // Assert
        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
    }

    @Test
    void shouldReturnPetListOrNotFoundWhenEmpty() {
        // Arrange
        when(this.clinicService.findAllPets()).thenReturn(List.of());
        when(this.petMapper.toPetsDto(anyCollection())).thenReturn(List.of());

        // Act
        var empty = this.controller.listPets();
        PetDto dto = new PetDto();
        when(this.clinicService.findAllPets()).thenReturn(List.of(new Pet()));
        when(this.petMapper.toPetsDto(anyCollection())).thenReturn(List.of(dto));
        var populated = this.controller.listPets();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, empty.getStatusCode());
        assertEquals(HttpStatus.OK, populated.getStatusCode());
        assertSame(dto, populated.getBody().get(0));
    }

    @Test
    void shouldUpdateExistingPetAndReturnNotFoundForMissingPet() {
        // Arrange
        Pet pet = new Pet();
        PetDto fields = new PetDto();
        fields.setName("Milo");
        fields.setBirthDate(LocalDate.of(2022, 8, 9));
        PetTypeDto typeDto = new PetTypeDto();
        typeDto.setId(5);
        fields.setType(typeDto);
        PetType type = new PetType();
        type.setId(5);
        when(this.clinicService.findPetById(1)).thenReturn(pet);
        when(this.clinicService.findPetById(9)).thenReturn(null);
        when(this.petMapper.toPetType(typeDto)).thenReturn(type);
        when(this.petMapper.toPetDto(pet)).thenReturn(fields);

        // Act
        var updated = this.controller.updatePet(1, fields);
        var missing = this.controller.updatePet(9, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, updated.getStatusCode());
        assertEquals("Milo", pet.getName());
        assertEquals(LocalDate.of(2022, 8, 9), pet.getBirthDate());
        assertSame(type, pet.getType());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).savePet(pet);
    }

    @Test
    void shouldDeleteExistingPetAndReturnNotFoundForMissingPet() {
        // Arrange
        Pet pet = new Pet();
        when(this.clinicService.findPetById(1)).thenReturn(pet);
        when(this.clinicService.findPetById(9)).thenReturn(null);

        // Act
        var deleted = this.controller.deletePet(1);
        var missing = this.controller.deletePet(9);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, deleted.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).deletePet(pet);
    }
}

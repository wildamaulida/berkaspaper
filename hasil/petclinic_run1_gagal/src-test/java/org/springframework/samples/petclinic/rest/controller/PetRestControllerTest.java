package org.springframework.samples.petclinic.rest.controller;

import java.time.LocalDate;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PetRestControllerTest {

    private ClinicService clinicService;
    private PetMapper petMapper;
    private PetRestController controller;

    @BeforeEach
    void setUp() {
        clinicService = mock(ClinicService.class);
        petMapper = mock(PetMapper.class);
        controller = new PetRestController(clinicService, petMapper);
    }

    @Test
    void shouldReturnPetWhenFound() {
        // Arrange
        Pet pet = pet(5);
        PetDto petDto = petDto("Milo");
        when(clinicService.findPetById(5)).thenReturn(pet);
        when(petMapper.toPetDto(pet)).thenReturn(petDto);

        // Act
        var response = controller.getPet(5);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(petDto, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenPetIsMissing() {
        // Arrange
        when(clinicService.findPetById(404)).thenReturn(null);

        // Act
        var response = controller.getPet(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(petMapper).toPetDto(null);
    }

    @Test
    void shouldListPetsWhenResultsExist() {
        // Arrange
        PetDto petDto = petDto("Milo");
        when(clinicService.findAllPets()).thenReturn(List.of(pet(5)));
        when(petMapper.toPetsDto(anyCollection())).thenReturn(List.of(petDto));

        // Act
        var response = controller.listPets();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(petDto), response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenPetListIsEmpty() {
        // Arrange
        when(clinicService.findAllPets()).thenReturn(List.of());
        when(petMapper.toPetsDto(anyCollection())).thenReturn(List.of());

        // Act
        var response = controller.listPets();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingPet() {
        // Arrange
        when(clinicService.findPetById(404)).thenReturn(null);

        // Act
        var response = controller.updatePet(404, petDto("Updated"));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).savePet(any(Pet.class));
    }

    @Test
    void shouldUpdateExistingPet() {
        // Arrange
        Pet pet = pet(5);
        PetDto fields = petDto("Updated Milo");
        PetType petType = new PetType();
        when(clinicService.findPetById(5)).thenReturn(pet);
        when(petMapper.toPetType(any(PetTypeDto.class))).thenReturn(petType);
        when(petMapper.toPetDto(pet)).thenReturn(fields);

        // Act
        var response = controller.updatePet(5, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertSame(fields, response.getBody());
        assertEquals("Updated Milo", pet.getName());
        assertSame(fields.getBirthDate(), pet.getBirthDate());
        assertSame(petType, pet.getType());
        verify(clinicService).savePet(pet);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingPet() {
        // Arrange
        when(clinicService.findPetById(404)).thenReturn(null);

        // Act
        var response = controller.deletePet(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).deletePet(any(Pet.class));
    }

    @Test
    void shouldDeleteExistingPet() {
        // Arrange
        Pet pet = pet(5);
        when(clinicService.findPetById(5)).thenReturn(pet);

        // Act
        var response = controller.deletePet(5);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clinicService).deletePet(pet);
    }

    private Pet pet(int id) {
        Pet pet = new Pet();
        pet.setId(id);
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        return pet;
    }

    private PetDto petDto(String name) {
        PetDto dto = new PetDto();
        dto.setName(name);
        dto.setBirthDate(LocalDate.of(2019, 3, 4));
        dto.setType(new PetTypeDto());
        return dto;
    }
}

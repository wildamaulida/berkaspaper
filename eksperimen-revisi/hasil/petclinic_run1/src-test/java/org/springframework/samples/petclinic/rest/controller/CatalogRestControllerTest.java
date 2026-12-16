package org.springframework.samples.petclinic.rest.controller;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.PetTypeMapper;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CatalogRestControllerTest {

    private ClinicService clinicService;
    private PetTypeMapper petTypeMapper;
    private SpecialtyMapper specialtyMapper;
    private PetTypeRestController petTypeController;
    private SpecialtyRestController specialtyController;

    @BeforeEach
    void setUp() {
        clinicService = mock(ClinicService.class);
        petTypeMapper = mock(PetTypeMapper.class);
        specialtyMapper = mock(SpecialtyMapper.class);
        petTypeController = new PetTypeRestController(clinicService, petTypeMapper);
        specialtyController = new SpecialtyRestController(clinicService, specialtyMapper);
    }

    @Test
    void shouldListPetTypes() {
        // Arrange
        PetType petType = petType(1, "cat");
        PetTypeDto dto = petTypeDto("cat");
        when(clinicService.findAllPetTypes()).thenReturn(List.of(petType));
        when(petTypeMapper.toPetTypeDtos(anyCollection())).thenReturn(List.of(dto));

        // Act
        var response = petTypeController.listPetTypes();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(dto), response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenPetTypesAreEmpty() {
        // Arrange
        when(clinicService.findAllPetTypes()).thenReturn(List.of());
        when(petTypeMapper.toPetTypeDtos(anyCollection())).thenReturn(List.of());

        // Act
        var response = petTypeController.listPetTypes();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void shouldReturnPetTypeWhenFound() {
        // Arrange
        PetType petType = petType(1, "cat");
        PetTypeDto dto = petTypeDto("cat");
        when(clinicService.findPetTypeById(1)).thenReturn(petType);
        when(petTypeMapper.toPetTypeDto(petType)).thenReturn(dto);

        // Act
        var response = petTypeController.getPetType(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenPetTypeIsMissing() {
        // Arrange
        when(clinicService.findPetTypeById(404)).thenReturn(null);

        // Act
        var response = petTypeController.getPetType(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(petTypeMapper, never()).toPetTypeDto(any(PetType.class));
    }

    @Test
    void shouldCreatePetTypeAndReturnLocation() {
        // Arrange
        PetTypeFieldsDto fields = new PetTypeFieldsDto();
        PetType petType = petType(7, "ferret");
        PetTypeDto dto = petTypeDto("ferret");
        when(petTypeMapper.toPetType(fields)).thenReturn(petType);
        when(petTypeMapper.toPetTypeDto(petType)).thenReturn(dto);

        // Act
        var response = petTypeController.addPetType(fields);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(dto, response.getBody());
        assertEquals("/api/pettypes/7", response.getHeaders().getLocation().getPath());
        verify(clinicService).savePetType(petType);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingPetType() {
        // Arrange
        when(clinicService.findPetTypeById(404)).thenReturn(null);

        // Act
        var response = petTypeController.updatePetType(404, petTypeDto("bird"));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).savePetType(any(PetType.class));
    }

    @Test
    void shouldUpdateExistingPetType() {
        // Arrange
        PetType petType = petType(2, "dog");
        PetTypeDto dto = petTypeDto("updated-dog");
        when(clinicService.findPetTypeById(2)).thenReturn(petType);
        when(petTypeMapper.toPetTypeDto(petType)).thenReturn(dto);

        // Act
        var response = petTypeController.updatePetType(2, dto);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertSame(dto, response.getBody());
        assertEquals("updated-dog", petType.getName());
        verify(clinicService).savePetType(petType);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingPetType() {
        // Arrange
        when(clinicService.findPetTypeById(404)).thenReturn(null);

        // Act
        var response = petTypeController.deletePetType(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).deletePetType(any(PetType.class));
    }

    @Test
    void shouldDeleteExistingPetType() {
        // Arrange
        PetType petType = petType(3, "snake");
        when(clinicService.findPetTypeById(3)).thenReturn(petType);

        // Act
        var response = petTypeController.deletePetType(3);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clinicService).deletePetType(petType);
    }

    @Test
    void shouldListSpecialties() {
        // Arrange
        Specialty specialty = specialty(1, "surgery");
        SpecialtyDto dto = specialtyDto("surgery");
        when(clinicService.findAllSpecialties()).thenReturn(List.of(specialty));
        when(specialtyMapper.toSpecialtyDtos(anyCollection())).thenReturn(List.of(dto));

        // Act
        var response = specialtyController.listSpecialties();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(dto), response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenSpecialtiesAreEmpty() {
        // Arrange
        when(clinicService.findAllSpecialties()).thenReturn(List.of());
        when(specialtyMapper.toSpecialtyDtos(anyCollection())).thenReturn(List.of());

        // Act
        var response = specialtyController.listSpecialties();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void shouldReturnSpecialtyWhenFound() {
        // Arrange
        Specialty specialty = specialty(1, "surgery");
        SpecialtyDto dto = specialtyDto("surgery");
        when(clinicService.findSpecialtyById(1)).thenReturn(specialty);
        when(specialtyMapper.toSpecialtyDto(specialty)).thenReturn(dto);

        // Act
        var response = specialtyController.getSpecialty(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenSpecialtyIsMissing() {
        // Arrange
        when(clinicService.findSpecialtyById(404)).thenReturn(null);

        // Act
        var response = specialtyController.getSpecialty(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(specialtyMapper, never()).toSpecialtyDto(any(Specialty.class));
    }

    @Test
    void shouldCreateSpecialtyAndReturnLocation() {
        // Arrange
        SpecialtyDto fields = specialtyDto("dentistry");
        Specialty specialty = specialty(8, "dentistry");
        SpecialtyDto dto = specialtyDto("dentistry");
        when(specialtyMapper.toSpecialty(fields)).thenReturn(specialty);
        when(specialtyMapper.toSpecialtyDto(specialty)).thenReturn(dto);

        // Act
        var response = specialtyController.addSpecialty(fields);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(dto, response.getBody());
        assertEquals("/api/specialties/8", response.getHeaders().getLocation().getPath());
        verify(clinicService).saveSpecialty(specialty);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingSpecialty() {
        // Arrange
        when(clinicService.findSpecialtyById(404)).thenReturn(null);

        // Act
        var response = specialtyController.updateSpecialty(404, specialtyDto("updated"));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).saveSpecialty(any(Specialty.class));
    }

    @Test
    void shouldUpdateExistingSpecialty() {
        // Arrange
        Specialty specialty = specialty(2, "surgery");
        SpecialtyDto dto = specialtyDto("updated-surgery");
        when(clinicService.findSpecialtyById(2)).thenReturn(specialty);
        when(specialtyMapper.toSpecialtyDto(specialty)).thenReturn(dto);

        // Act
        var response = specialtyController.updateSpecialty(2, dto);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertSame(dto, response.getBody());
        assertEquals("updated-surgery", specialty.getName());
        verify(clinicService).saveSpecialty(specialty);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingSpecialty() {
        // Arrange
        when(clinicService.findSpecialtyById(404)).thenReturn(null);

        // Act
        var response = specialtyController.deleteSpecialty(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).deleteSpecialty(any(Specialty.class));
    }

    @Test
    void shouldDeleteExistingSpecialty() {
        // Arrange
        Specialty specialty = specialty(3, "radiology");
        when(clinicService.findSpecialtyById(3)).thenReturn(specialty);

        // Act
        var response = specialtyController.deleteSpecialty(3);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clinicService).deleteSpecialty(specialty);
    }

    private PetType petType(int id, String name) {
        PetType petType = new PetType();
        petType.setId(id);
        petType.setName(name);
        return petType;
    }

    private PetTypeDto petTypeDto(String name) {
        PetTypeDto dto = new PetTypeDto();
        dto.setName(name);
        return dto;
    }

    private Specialty specialty(int id, String name) {
        Specialty specialty = new Specialty();
        specialty.setId(id);
        specialty.setName(name);
        return specialty;
    }

    private SpecialtyDto specialtyDto(String name) {
        SpecialtyDto dto = new SpecialtyDto();
        dto.setName(name);
        return dto;
    }
}

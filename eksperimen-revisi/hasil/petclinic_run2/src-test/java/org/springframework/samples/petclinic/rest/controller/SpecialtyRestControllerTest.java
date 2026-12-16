package org.springframework.samples.petclinic.rest.controller;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SpecialtyRestControllerTest {

    private ClinicService clinicService;
    private SpecialtyMapper specialtyMapper;
    private SpecialtyRestController controller;

    @BeforeEach
    void setUp() {
        this.clinicService = mock(ClinicService.class);
        this.specialtyMapper = mock(SpecialtyMapper.class);
        this.controller = new SpecialtyRestController(this.clinicService, this.specialtyMapper);
    }

    @Test
    void shouldListSpecialtiesOrReturnNotFoundWhenEmpty() {
        // Arrange
        when(this.clinicService.findAllSpecialties()).thenReturn(List.of());
        when(this.specialtyMapper.toSpecialtyDtos(anyCollection())).thenReturn(List.of());

        // Act
        var empty = this.controller.listSpecialties();
        SpecialtyDto dto = new SpecialtyDto();
        when(this.clinicService.findAllSpecialties()).thenReturn(List.of(new Specialty()));
        when(this.specialtyMapper.toSpecialtyDtos(anyCollection())).thenReturn(List.of(dto));
        var populated = this.controller.listSpecialties();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, empty.getStatusCode());
        assertEquals(HttpStatus.OK, populated.getStatusCode());
        assertSame(dto, populated.getBody().get(0));
    }

    @Test
    void shouldFindSpecialtyOrReturnNotFound() {
        // Arrange
        Specialty specialty = new Specialty();
        SpecialtyDto dto = new SpecialtyDto();
        when(this.clinicService.findSpecialtyById(1)).thenReturn(specialty);
        when(this.clinicService.findSpecialtyById(9)).thenReturn(null);
        when(this.specialtyMapper.toSpecialtyDto(specialty)).thenReturn(dto);

        // Act
        var found = this.controller.getSpecialty(1);
        var missing = this.controller.getSpecialty(9);

        // Assert
        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
    }

    @Test
    void shouldCreateSpecialtyAndSetLocation() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setId(8);
        SpecialtyDto dto = new SpecialtyDto();
        when(this.specialtyMapper.toSpecialty(any(SpecialtyDto.class))).thenReturn(specialty);
        when(this.specialtyMapper.toSpecialtyDto(specialty)).thenReturn(dto);

        // Act
        var response = this.controller.addSpecialty(dto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("/api/specialties/8", response.getHeaders().getLocation().toString());
        assertSame(dto, response.getBody());
        verify(this.clinicService).saveSpecialty(specialty);
    }

    @Test
    void shouldUpdateOrDeleteSpecialtyAndHandleMissingId() {
        // Arrange
        Specialty specialty = new Specialty();
        SpecialtyDto dto = new SpecialtyDto();
        dto.setName("Dermatology");
        when(this.clinicService.findSpecialtyById(1)).thenReturn(specialty);
        when(this.clinicService.findSpecialtyById(9)).thenReturn(null);
        when(this.specialtyMapper.toSpecialtyDto(specialty)).thenReturn(dto);

        // Act
        var updated = this.controller.updateSpecialty(1, dto);
        var missingUpdate = this.controller.updateSpecialty(9, dto);
        var deleted = this.controller.deleteSpecialty(1);
        var missingDelete = this.controller.deleteSpecialty(9);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, updated.getStatusCode());
        assertEquals("Dermatology", specialty.getName());
        assertEquals(HttpStatus.NOT_FOUND, missingUpdate.getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, deleted.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, missingDelete.getStatusCode());
        verify(this.clinicService).saveSpecialty(specialty);
        verify(this.clinicService).deleteSpecialty(specialty);
    }
}

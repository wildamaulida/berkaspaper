package org.springframework.samples.petclinic.rest.controller;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.mapper.VetMapper;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VetRestControllerTest {

    private ClinicService clinicService;
    private VetMapper vetMapper;
    private SpecialtyMapper specialtyMapper;
    private VetRestController controller;

    @BeforeEach
    void setUp() {
        this.clinicService = mock(ClinicService.class);
        this.vetMapper = mock(VetMapper.class);
        this.specialtyMapper = mock(SpecialtyMapper.class);
        this.controller = new VetRestController(this.clinicService, this.vetMapper, this.specialtyMapper);
    }

    @Test
    void shouldListVetsAndReportEmptyResultAsNotFound() {
        // Arrange
        when(this.clinicService.findAllVets()).thenReturn(List.of());
        when(this.vetMapper.toVetDtos(anyCollection())).thenReturn(List.of());

        // Act
        var empty = this.controller.listVets();
        VetDto dto = new VetDto();
        when(this.clinicService.findAllVets()).thenReturn(List.of(new Vet()));
        when(this.vetMapper.toVetDtos(anyCollection())).thenReturn(List.of(dto));
        var populated = this.controller.listVets();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, empty.getStatusCode());
        assertEquals(HttpStatus.OK, populated.getStatusCode());
        assertSame(dto, populated.getBody().get(0));
    }

    @Test
    void shouldFindVetOrReturnNotFound() {
        // Arrange
        Vet vet = new Vet();
        VetDto dto = new VetDto();
        when(this.clinicService.findVetById(1)).thenReturn(vet);
        when(this.clinicService.findVetById(9)).thenReturn(null);
        when(this.vetMapper.toVetDto(vet)).thenReturn(dto);

        // Act
        var found = this.controller.getVet(1);
        var missing = this.controller.getVet(9);

        // Assert
        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
    }

    @Test
    void shouldCreateVetWithOrWithoutMatchingSpecialties() {
        // Arrange
        Vet withoutSpecialty = new Vet();
        withoutSpecialty.setId(3);
        VetDto noSpecialtiesDto = new VetDto();
        noSpecialtiesDto.setFirstName("No specialty");
        when(this.vetMapper.toVet(noSpecialtiesDto)).thenReturn(withoutSpecialty);
        when(this.vetMapper.toVetDto(withoutSpecialty)).thenReturn(noSpecialtiesDto);

        Specialty requested = new Specialty();
        requested.setName("Surgery");
        Specialty canonical = new Specialty();
        canonical.setId(8);
        canonical.setName("Surgery");
        Vet withSpecialty = new Vet();
        withSpecialty.setId(4);
        withSpecialty.addSpecialty(requested);
        VetDto withSpecialtiesDto = new VetDto();
        withSpecialtiesDto.setFirstName("With specialty");
        when(this.vetMapper.toVet(withSpecialtiesDto)).thenReturn(withSpecialty);
        when(this.clinicService.findSpecialtiesByNameIn(Set.of("Surgery"))).thenReturn(List.of(canonical));
        when(this.vetMapper.toVetDto(withSpecialty)).thenReturn(withSpecialtiesDto);

        // Act
        var noSpecialties = this.controller.addVet(noSpecialtiesDto);
        var withSpecialties = this.controller.addVet(withSpecialtiesDto);

        // Assert
        assertEquals(HttpStatus.CREATED, noSpecialties.getStatusCode());
        assertEquals("/api/vets/3", noSpecialties.getHeaders().getLocation().toString());
        assertEquals(HttpStatus.CREATED, withSpecialties.getStatusCode());
        assertEquals("/api/vets/4", withSpecialties.getHeaders().getLocation().toString());
        assertSame(canonical, withSpecialty.getSpecialties().get(0));
        verify(this.clinicService, never()).findSpecialtiesByNameIn(Set.of());
        verify(this.clinicService).saveVet(withoutSpecialty);
        verify(this.clinicService).saveVet(withSpecialty);
    }

    @Test
    void shouldUpdateVetSpecialtiesAndHandleMissingVet() {
        // Arrange
        Vet vet = new Vet();
        vet.setFirstName("Before");
        Specialty oldSpecialty = new Specialty();
        oldSpecialty.setName("Old");
        vet.addSpecialty(oldSpecialty);
        Specialty mappedSpecialty = new Specialty();
        mappedSpecialty.setName("New");
        when(this.clinicService.findVetById(1)).thenReturn(vet);
        when(this.clinicService.findVetById(9)).thenReturn(null);
        when(this.specialtyMapper.toSpecialtys(any())).thenReturn(List.of(mappedSpecialty));
        when(this.clinicService.findSpecialtiesByNameIn(Set.of("New"))).thenReturn(List.of(mappedSpecialty));
        VetDto dto = new VetDto();
        dto.setFirstName("After");
        dto.setLastName("Person");
        dto.setSpecialties(List.of(new SpecialtyDto()));
        when(this.vetMapper.toVetDto(vet)).thenReturn(dto);

        // Act
        var updated = this.controller.updateVet(1, dto);
        var missing = this.controller.updateVet(9, dto);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, updated.getStatusCode());
        assertEquals("After", vet.getFirstName());
        assertEquals("Person", vet.getLastName());
        assertEquals(1, vet.getNrOfSpecialties());
        assertEquals("New", vet.getSpecialties().get(0).getName());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).saveVet(vet);
    }

    @Test
    void shouldUpdateVetWithoutLookingUpAnEmptySpecialtySet() {
        // Arrange
        Vet vet = new Vet();
        vet.addSpecialty(new Specialty());
        when(this.clinicService.findVetById(2)).thenReturn(vet);
        when(this.specialtyMapper.toSpecialtys(List.of())).thenReturn(List.of());
        VetDto dto = new VetDto();
        dto.setSpecialties(List.of());

        // Act
        var response = this.controller.updateVet(2, dto);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertEquals(0, vet.getNrOfSpecialties());
        verify(this.clinicService, never()).findSpecialtiesByNameIn(Set.of());
        verify(this.clinicService).saveVet(vet);
    }

    @Test
    void shouldDeleteVetOrReturnNotFound() {
        // Arrange
        Vet vet = new Vet();
        when(this.clinicService.findVetById(1)).thenReturn(vet);
        when(this.clinicService.findVetById(9)).thenReturn(null);

        // Act
        var deleted = this.controller.deleteVet(1);
        var missing = this.controller.deleteVet(9);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, deleted.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
        verify(this.clinicService).deleteVet(vet);
    }
}

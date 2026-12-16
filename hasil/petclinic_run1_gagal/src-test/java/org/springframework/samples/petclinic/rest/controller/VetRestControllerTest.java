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
        clinicService = mock(ClinicService.class);
        vetMapper = mock(VetMapper.class);
        specialtyMapper = mock(SpecialtyMapper.class);
        controller = new VetRestController(clinicService, vetMapper, specialtyMapper);
    }

    @Test
    void shouldListVets() {
        // Arrange
        Vet vet = vet(1, "Carter");
        VetDto dto = vetDto("Carter", List.of());
        when(clinicService.findAllVets()).thenReturn(List.of(vet));
        when(vetMapper.toVetDtos(anyCollection())).thenReturn(List.of(dto));

        // Act
        var response = controller.listVets();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(dto), response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenVetListIsEmpty() {
        // Arrange
        when(clinicService.findAllVets()).thenReturn(List.of());
        when(vetMapper.toVetDtos(anyCollection())).thenReturn(List.of());

        // Act
        var response = controller.listVets();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void shouldReturnVetWhenFound() {
        // Arrange
        Vet vet = vet(1, "Carter");
        VetDto dto = vetDto("Carter", List.of());
        when(clinicService.findVetById(1)).thenReturn(vet);
        when(vetMapper.toVetDto(vet)).thenReturn(dto);

        // Act
        var response = controller.getVet(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenVetDoesNotExist() {
        // Arrange
        when(clinicService.findVetById(404)).thenReturn(null);

        // Act
        var response = controller.getVet(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(vetMapper, never()).toVetDto(any(Vet.class));
    }

    @Test
    void shouldCreateVetWithoutSpecialties() {
        // Arrange
        VetDto request = vetDto("New", List.of());
        Vet vet = vet(7, "New");
        VetDto responseDto = vetDto("New", List.of());
        when(vetMapper.toVet(request)).thenReturn(vet);
        when(vetMapper.toVetDto(vet)).thenReturn(responseDto);

        // Act
        var response = controller.addVet(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(responseDto, response.getBody());
        assertEquals("/api/vets/7", response.getHeaders().getLocation().getPath());
        verify(clinicService, never()).findSpecialtiesByNameIn(any());
        verify(clinicService).saveVet(vet);
    }

    @Test
    void shouldResolveVetSpecialtiesBeforeCreatingVet() {
        // Arrange
        SpecialtyDto specialtyDto = new SpecialtyDto();
        specialtyDto.setName("surgery");
        VetDto request = vetDto("New", List.of(specialtyDto));
        Vet vet = vet(7, "New");
        Specialty specialty = specialty(2, "surgery");
        vet.addSpecialty(specialty(0, "surgery"));
        VetDto responseDto = vetDto("New", List.of(specialtyDto));
        when(vetMapper.toVet(request)).thenReturn(vet);
        when(clinicService.findSpecialtiesByNameIn(Set.of("surgery"))).thenReturn(List.of(specialty));
        when(vetMapper.toVetDto(vet)).thenReturn(responseDto);

        // Act
        var response = controller.addVet(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(1, vet.getNrOfSpecialties());
        assertEquals("surgery", vet.getSpecialties().get(0).getName());
        verify(clinicService).findSpecialtiesByNameIn(Set.of("surgery"));
        verify(clinicService).saveVet(vet);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingVet() {
        // Arrange
        when(clinicService.findVetById(404)).thenReturn(null);

        // Act
        var response = controller.updateVet(404, vetDto("Updated", List.of()));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).saveVet(any(Vet.class));
    }

    @Test
    void shouldUpdateVetAndClearSpecialtiesWhenNewListIsEmpty() {
        // Arrange
        Vet vet = vet(3, "Douglas");
        vet.addSpecialty(specialty(1, "radiology"));
        VetDto request = vetDto("Updated", List.of());
        when(clinicService.findVetById(3)).thenReturn(vet);
        when(specialtyMapper.toSpecialtys(List.of())).thenReturn(List.of());
        when(vetMapper.toVetDto(vet)).thenReturn(request);

        // Act
        var response = controller.updateVet(3, request);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertEquals("Updated", vet.getLastName());
        assertEquals(0, vet.getNrOfSpecialties());
        verify(clinicService, never()).findSpecialtiesByNameIn(any());
        verify(clinicService).saveVet(vet);
    }

    @Test
    void shouldUpdateVetAndResolveNonEmptySpecialties() {
        // Arrange
        Vet vet = vet(3, "Douglas");
        VetDto request = vetDto("Updated", List.of(new SpecialtyDto().name("dentistry")));
        Specialty specialty = specialty(3, "dentistry");
        when(clinicService.findVetById(3)).thenReturn(vet);
        when(specialtyMapper.toSpecialtys(request.getSpecialties())).thenReturn(List.of(specialty(0, "dentistry")));
        when(clinicService.findSpecialtiesByNameIn(Set.of("dentistry"))).thenReturn(List.of(specialty));
        when(vetMapper.toVetDto(vet)).thenReturn(request);

        // Act
        var response = controller.updateVet(3, request);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertEquals(1, vet.getNrOfSpecialties());
        assertSame(specialty, vet.getSpecialties().get(0));
        verify(clinicService).findSpecialtiesByNameIn(Set.of("dentistry"));
        verify(clinicService).saveVet(vet);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingVet() {
        // Arrange
        when(clinicService.findVetById(404)).thenReturn(null);

        // Act
        var response = controller.deleteVet(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).deleteVet(any(Vet.class));
    }

    @Test
    void shouldDeleteExistingVet() {
        // Arrange
        Vet vet = vet(3, "Douglas");
        when(clinicService.findVetById(3)).thenReturn(vet);

        // Act
        var response = controller.deleteVet(3);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clinicService).deleteVet(vet);
    }

    private Vet vet(int id, String lastName) {
        Vet vet = new Vet();
        vet.setId(id);
        vet.setFirstName("Vet");
        vet.setLastName(lastName);
        return vet;
    }

    private Specialty specialty(int id, String name) {
        Specialty specialty = new Specialty();
        specialty.setId(id);
        specialty.setName(name);
        return specialty;
    }

    private VetDto vetDto(String lastName, List<SpecialtyDto> specialties) {
        VetDto dto = new VetDto();
        dto.setFirstName("Vet");
        dto.setLastName(lastName);
        dto.setSpecialties(specialties);
        return dto;
    }
}

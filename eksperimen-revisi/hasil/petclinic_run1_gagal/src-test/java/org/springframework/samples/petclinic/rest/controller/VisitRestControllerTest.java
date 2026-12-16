package org.springframework.samples.petclinic.rest.controller;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.VisitMapper;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.samples.petclinic.service.ClinicService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyCollection;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VisitRestControllerTest {

    private ClinicService clinicService;
    private VisitMapper visitMapper;
    private VisitRestController controller;

    @BeforeEach
    void setUp() {
        clinicService = mock(ClinicService.class);
        visitMapper = mock(VisitMapper.class);
        controller = new VisitRestController(clinicService, visitMapper);
    }

    @Test
    void shouldListVisits() {
        // Arrange
        Visit visit = visit(1, "rabies shot");
        VisitDto dto = visitDto(1, "rabies shot");
        when(clinicService.findAllVisits()).thenReturn(List.of(visit));
        when(visitMapper.toVisitsDto(anyCollection())).thenReturn(List.of(dto));

        // Act
        var response = controller.listVisits();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(List.of(dto), response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenVisitListIsEmpty() {
        // Arrange
        when(clinicService.findAllVisits()).thenReturn(List.of());
        when(visitMapper.toVisitsDto(anyCollection())).thenReturn(List.of());

        // Act
        var response = controller.listVisits();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void shouldReturnVisitWhenFound() {
        // Arrange
        Visit visit = visit(1, "rabies shot");
        VisitDto dto = visitDto(1, "rabies shot");
        when(clinicService.findVisitById(1)).thenReturn(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(dto);

        // Act
        var response = controller.getVisit(1);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenVisitDoesNotExist() {
        // Arrange
        when(clinicService.findVisitById(404)).thenReturn(null);

        // Act
        var response = controller.getVisit(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(visitMapper, never()).toVisitDto(any(Visit.class));
    }

    @Test
    void shouldCreateVisitAndReturnLocation() {
        // Arrange
        VisitDto request = visitDto(null, "new visit");
        Visit visit = visit(9, "new visit");
        VisitDto responseDto = visitDto(9, "new visit");
        when(visitMapper.toVisit(request)).thenReturn(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(responseDto);

        // Act
        var response = controller.addVisit(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(responseDto, response.getBody());
        assertEquals("/api/visits/9", response.getHeaders().getLocation().getPath());
        verify(clinicService).saveVisit(visit);
    }

    @Test
    void shouldReturnNotFoundWhenUpdatingMissingVisit() {
        // Arrange
        when(clinicService.findVisitById(404)).thenReturn(null);

        // Act
        var response = controller.updateVisit(404, visitFields("updated"));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).saveVisit(any(Visit.class));
    }

    @Test
    void shouldUpdateExistingVisit() {
        // Arrange
        Visit visit = visit(1, "old description");
        VisitFieldsDto fields = visitFields("updated description");
        VisitDto dto = visitDto(1, "updated description");
        when(clinicService.findVisitById(1)).thenReturn(visit);
        when(visitMapper.toVisitDto(visit)).thenReturn(dto);

        // Act
        var response = controller.updateVisit(1, fields);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertSame(dto, response.getBody());
        assertEquals(fields.getDate(), visit.getDate());
        assertEquals("updated description", visit.getDescription());
        verify(clinicService).saveVisit(visit);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingVisit() {
        // Arrange
        when(clinicService.findVisitById(404)).thenReturn(null);

        // Act
        var response = controller.deleteVisit(404);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(clinicService, never()).deleteVisit(any(Visit.class));
    }

    @Test
    void shouldDeleteExistingVisit() {
        // Arrange
        Visit visit = visit(4, "rabies shot");
        when(clinicService.findVisitById(4)).thenReturn(visit);

        // Act
        var response = controller.deleteVisit(4);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(clinicService).deleteVisit(visit);
    }

    private Visit visit(int id, String description) {
        Visit visit = new Visit();
        visit.setId(id);
        visit.setDate(LocalDate.of(2022, 1, 2));
        visit.setDescription(description);
        return visit;
    }

    private VisitDto visitDto(Integer id, String description) {
        VisitDto dto = new VisitDto();
        dto.setId(id);
        dto.setDate(LocalDate.of(2022, 1, 2));
        dto.setDescription(description);
        dto.setPetId(7);
        return dto;
    }

    private VisitFieldsDto visitFields(String description) {
        VisitFieldsDto dto = new VisitFieldsDto();
        dto.setDate(LocalDate.of(2023, 4, 5));
        dto.setDescription(description);
        return dto;
    }
}

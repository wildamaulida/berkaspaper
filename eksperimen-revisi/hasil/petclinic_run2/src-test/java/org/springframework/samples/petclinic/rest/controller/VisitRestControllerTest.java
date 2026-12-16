package org.springframework.samples.petclinic.rest.controller;

import java.util.List;
import java.time.LocalDate;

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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VisitRestControllerTest {

    private ClinicService clinicService;
    private VisitMapper visitMapper;
    private VisitRestController controller;

    @BeforeEach
    void setUp() {
        this.clinicService = mock(ClinicService.class);
        this.visitMapper = mock(VisitMapper.class);
        this.controller = new VisitRestController(this.clinicService, this.visitMapper);
    }

    @Test
    void shouldListVisitsAndReturnNotFoundWhenNoneExist() {
        // Arrange
        when(this.clinicService.findAllVisits()).thenReturn(List.of());
        when(this.visitMapper.toVisitsDto(anyCollection())).thenReturn(List.of());

        // Act
        var empty = this.controller.listVisits();
        VisitDto dto = new VisitDto();
        when(this.clinicService.findAllVisits()).thenReturn(List.of(new Visit()));
        when(this.visitMapper.toVisitsDto(anyCollection())).thenReturn(List.of(dto));
        var populated = this.controller.listVisits();

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, empty.getStatusCode());
        assertEquals(HttpStatus.OK, populated.getStatusCode());
        assertSame(dto, populated.getBody().get(0));
    }

    @Test
    void shouldFindVisitOrReturnNotFound() {
        // Arrange
        Visit visit = new Visit();
        VisitDto dto = new VisitDto();
        when(this.clinicService.findVisitById(1)).thenReturn(visit);
        when(this.clinicService.findVisitById(9)).thenReturn(null);
        when(this.visitMapper.toVisitDto(visit)).thenReturn(dto);

        // Act
        var found = this.controller.getVisit(1);
        var missing = this.controller.getVisit(9);

        // Assert
        assertEquals(HttpStatus.OK, found.getStatusCode());
        assertSame(dto, found.getBody());
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());
    }

    @Test
    void shouldCreateVisitAndReturnLocation() {
        // Arrange
        Visit visit = new Visit();
        visit.setId(5);
        VisitDto input = new VisitDto();
        VisitDto output = new VisitDto();
        when(this.visitMapper.toVisit(input)).thenReturn(visit);
        when(this.visitMapper.toVisitDto(visit)).thenReturn(output);

        // Act
        var response = this.controller.addVisit(input);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("/api/visits/5", response.getHeaders().getLocation().toString());
        assertSame(output, response.getBody());
        verify(this.clinicService).saveVisit(visit);
    }

    @Test
    void shouldUpdateOrDeleteVisitAndHandleMissingId() {
        // Arrange
        Visit visit = new Visit();
        VisitFieldsDto fields = new VisitFieldsDto();
        fields.setDate(LocalDate.of(2023, 6, 7));
        fields.setDescription("follow-up");
        VisitDto dto = new VisitDto();
        when(this.clinicService.findVisitById(1)).thenReturn(visit);
        when(this.clinicService.findVisitById(9)).thenReturn(null);
        when(this.visitMapper.toVisitDto(visit)).thenReturn(dto);

        // Act
        var updated = this.controller.updateVisit(1, fields);
        var missingUpdate = this.controller.updateVisit(9, fields);
        var deleted = this.controller.deleteVisit(1);
        var missingDelete = this.controller.deleteVisit(9);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, updated.getStatusCode());
        assertSame(dto, updated.getBody());
        assertEquals(LocalDate.of(2023, 6, 7), visit.getDate());
        assertEquals("follow-up", visit.getDescription());
        assertEquals(HttpStatus.NOT_FOUND, missingUpdate.getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, deleted.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, missingDelete.getStatusCode());
        verify(this.clinicService).saveVisit(visit);
        verify(this.clinicService).deleteVisit(visit);
    }
}

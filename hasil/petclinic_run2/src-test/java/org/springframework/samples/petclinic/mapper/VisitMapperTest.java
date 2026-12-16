package org.springframework.samples.petclinic.mapper;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class VisitMapperTest {

    private final VisitMapper mapper = Mappers.getMapper(VisitMapper.class);

    @Test
    void shouldMapVisitPetIdentityAndScalarFields() {
        // Arrange
        Visit visit = new Visit();
        visit.setId(7);
        visit.setDate(LocalDate.of(2024, 5, 6));
        visit.setDescription("annual checkup");
        Pet pet = new Pet();
        pet.setId(3);
        visit.setPet(pet);
        VisitDto input = new VisitDto();
        input.setId(8);
        input.setDate(LocalDate.of(2023, 1, 2));
        input.setDescription("follow-up");
        input.setPetId(5);
        VisitFieldsDto fields = new VisitFieldsDto();
        fields.setDate(LocalDate.of(2022, 3, 4));
        fields.setDescription("new visit");
        Visit visitWithoutPet = new Visit();
        visitWithoutPet.setDate(LocalDate.of(2024, 5, 6));
        visitWithoutPet.setDescription("unlinked");

        // Act
        VisitDto dto = this.mapper.toVisitDto(visit);
        VisitDto unlinkedDto = this.mapper.toVisitDto(visitWithoutPet);
        Visit mappedVisit = this.mapper.toVisit(input);
        Visit createdVisit = this.mapper.toVisit(fields);
        var visitDtos = this.mapper.toVisitsDto(List.of(visit));

        // Assert
        assertEquals(7, dto.getId());
        assertEquals(3, dto.getPetId());
        assertEquals("annual checkup", dto.getDescription());
        assertEquals(LocalDate.of(2024, 5, 6), dto.getDate());
        assertNull(unlinkedDto.getPetId());
        assertEquals(8, mappedVisit.getId());
        assertEquals(5, mappedVisit.getPet().getId());
        assertEquals(LocalDate.of(2023, 1, 2), mappedVisit.getDate());
        assertEquals("follow-up", mappedVisit.getDescription());
        assertNull(createdVisit.getId());
        assertNull(createdVisit.getPet());
        assertEquals(LocalDate.of(2022, 3, 4), createdVisit.getDate());
        assertEquals("new visit", createdVisit.getDescription());
        assertEquals(List.of(), this.mapper.toVisitsDto(List.of()));
        assertEquals(1, visitDtos.size());
        assertEquals(3, visitDtos.iterator().next().getPetId());
        assertNull(this.mapper.toVisitDto(null));
        assertNull(this.mapper.toVisit((VisitDto) null));
        assertNull(this.mapper.toVisit((VisitFieldsDto) null));
        assertNull(this.mapper.toVisitsDto(null));
    }
}

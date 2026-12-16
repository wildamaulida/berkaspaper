package org.springframework.samples.petclinic.mapper;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class SpecialtyMapperTest {

    private final SpecialtyMapper mapper = Mappers.getMapper(SpecialtyMapper.class);

    @Test
    void shouldMapSpecialtyNameInBothDirections() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setName("Surgery");

        // Act
        SpecialtyDto dto = this.mapper.toSpecialtyDto(specialty);
        Specialty mappedSpecialty = this.mapper.toSpecialty(dto);

        // Assert
        assertEquals("Surgery", dto.getName());
        assertEquals("Surgery", mappedSpecialty.getName());
    }

    @Test
    void shouldMapSpecialtyCollectionsAndReturnNullForNullInputs() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setId(5);
        specialty.setName("Dentistry");
        SpecialtyDto dto = this.mapper.toSpecialtyDto(specialty);

        // Act
        var dtoCollection = this.mapper.toSpecialtyDtos(List.of(specialty));
        var specialtyCollection = this.mapper.toSpecialtys(List.of(dto));

        // Assert
        assertEquals(1, dtoCollection.size());
        assertEquals("Dentistry", dtoCollection.iterator().next().getName());
        assertEquals(1, specialtyCollection.size());
        assertEquals(5, specialtyCollection.iterator().next().getId());
        assertEquals(List.of(), this.mapper.toSpecialtyDtos(List.of()));
        assertEquals(List.of(), this.mapper.toSpecialtys(List.of()));
        assertNull(this.mapper.toSpecialty(null));
        assertNull(this.mapper.toSpecialtyDto(null));
        assertNull(this.mapper.toSpecialtyDtos(null));
        assertNull(this.mapper.toSpecialtys(null));
    }
}

package org.springframework.samples.petclinic.mapper;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.rest.dto.VetFieldsDto;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class VetMapperTest {

    private final VetMapper mapper = configuredMapper();

    private static VetMapper configuredMapper() {
        VetMapper mapper = Mappers.getMapper(VetMapper.class);
        ReflectionTestUtils.setField(mapper, "specialtyMapper", Mappers.getMapper(SpecialtyMapper.class));
        return mapper;
    }

    @Test
    void shouldMapVetAndNestedSpecialtiesBothWays() {
        // Arrange
        Specialty specialty = new Specialty();
        specialty.setId(2);
        specialty.setName("Dentistry");
        Vet vet = new Vet();
        vet.setId(4);
        vet.setFirstName("Helen");
        vet.setLastName("Leary");
        vet.addSpecialty(specialty);
        VetFieldsDto fields = new VetFieldsDto();
        fields.setFirstName("Alex");
        fields.setLastName("Smith");
        SpecialtyDto specialtyDto = new SpecialtyDto();
        specialtyDto.setName("Surgery");
        fields.setSpecialties(List.of(specialtyDto));

        // Act
        VetDto dto = this.mapper.toVetDto(vet);
        Vet mappedVet = this.mapper.toVet(dto);
        Vet createdVet = this.mapper.toVet(fields);
        var vetDtos = this.mapper.toVetDtos(List.of(vet));

        // Assert
        assertEquals(4, dto.getId());
        assertEquals("Helen", dto.getFirstName());
        assertEquals("Leary", dto.getLastName());
        assertEquals("Dentistry", dto.getSpecialties().get(0).getName());
        assertEquals(4, mappedVet.getId());
        assertEquals("Helen", mappedVet.getFirstName());
        assertEquals("Leary", mappedVet.getLastName());
        assertEquals("Dentistry", mappedVet.getSpecialties().get(0).getName());
        assertNull(createdVet.getId());
        assertEquals("Alex", createdVet.getFirstName());
        assertEquals("Smith", createdVet.getLastName());
        assertEquals("Surgery", createdVet.getSpecialties().get(0).getName());
        assertEquals(List.of(), this.mapper.toVetDtos(List.of()));
        assertEquals(1, vetDtos.size());
        assertEquals("Helen", vetDtos.iterator().next().getFirstName());
        assertNull(this.mapper.toVetDto(null));
        assertNull(this.mapper.toVet((VetDto) null));
        assertNull(this.mapper.toVet((VetFieldsDto) null));
        assertNull(this.mapper.toVetDtos(null));
    }

    @Test
    void shouldPreserveNullSpecialtyCollectionsAtMapperBoundary() {
        // Arrange
        Vet vetWithoutSpecialties = mock(Vet.class);
        when(vetWithoutSpecialties.getSpecialties()).thenReturn(null);

        // Act
        VetDto mappedDto = this.mapper.toVetDto(vetWithoutSpecialties);

        // Assert
        assertNull(mappedDto.getSpecialties());
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapVetDtoWithNullSpecialtiesToAnEmptyCollection() {
        // Arrange
        VetDto dto = new VetDto();
        dto.setSpecialties(null);

        // Act
        Vet vet = this.mapper.toVet(dto);

        // Assert
        assertEquals(List.of(), vet.getSpecialties());
    }
}

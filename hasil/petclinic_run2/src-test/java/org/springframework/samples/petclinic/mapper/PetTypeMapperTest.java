package org.springframework.samples.petclinic.mapper;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PetTypeMapperTest {

    private final PetTypeMapper mapper = Mappers.getMapper(PetTypeMapper.class);

    @Test
    void shouldMapPetTypeBothWaysAndIgnoreIdentityForFieldsDto() {
        // Arrange
        PetType type = new PetType();
        type.setId(2);
        type.setName("cat");
        PetTypeFieldsDto fields = new PetTypeFieldsDto();
        fields.setName("dog");

        // Act
        PetTypeDto dto = this.mapper.toPetTypeDto(type);
        PetType mappedType = this.mapper.toPetType(dto);
        PetType createdType = this.mapper.toPetType(fields);
        PetTypeFieldsDto mappedFields = this.mapper.toPetTypeFieldsDto(type);

        // Assert
        assertEquals(2, dto.getId());
        assertEquals("cat", dto.getName());
        assertEquals(2, mappedType.getId());
        assertEquals("cat", mappedType.getName());
        assertNull(createdType.getId());
        assertEquals("dog", createdType.getName());
        assertEquals("cat", mappedFields.getName());
        assertEquals(List.of(), this.mapper.toPetTypeDtos(List.of()));
        assertEquals(1, this.mapper.toPetTypeDtos(List.of(type)).size());
        assertNull(this.mapper.toPetType((PetTypeFieldsDto) null));
        assertNull(this.mapper.toPetTypeDto(null));
        assertNull(this.mapper.toPetType((PetTypeDto) null));
        assertNull(this.mapper.toPetTypeFieldsDto(null));
        assertNull(this.mapper.toPetTypeDtos(null));
    }
}

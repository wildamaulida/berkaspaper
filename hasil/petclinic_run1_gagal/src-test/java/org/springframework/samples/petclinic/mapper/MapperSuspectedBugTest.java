package org.springframework.samples.petclinic.mapper;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.jpa.show-sql=false")
@ActiveProfiles({ "h2", "jpa" })
class MapperSuspectedBugTest {

    @Autowired
    private OwnerMapper ownerMapper;

    @Autowired
    private PetMapper petMapper;

    @Autowired
    private VetMapper vetMapper;

    @Test
    @Tag("suspected-bug")
    void shouldMapOwnerWithNullPetCollectionAsEmpty() {
        // Arrange
        OwnerDto dto = new OwnerDto().pets(null);

        // Act
        Owner mapped = ownerMapper.toOwner(dto);

        // Assert
        assertTrue(mapped.getPets().isEmpty());
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapPetWithNullVisitCollectionAsEmpty() {
        // Arrange
        PetDto dto = new PetDto("Milo", LocalDate.of(2020, 2, 3), new PetTypeDto("cat", 3), 21, List.of())
            .ownerId(11);
        dto.setVisits(null);

        // Act
        Pet mapped = petMapper.toPet(dto);

        // Assert
        assertTrue(mapped.getVisits().isEmpty());
    }

    @Test
    @Tag("suspected-bug")
    void shouldMapVetWithNullSpecialtyCollectionAsEmpty() {
        // Arrange
        VetDto dto = new VetDto("Helen", "Leary", null, 8);

        // Act
        Vet mapped = vetMapper.toVet(dto);

        // Assert
        assertTrue(mapped.getSpecialties().isEmpty());
    }
}

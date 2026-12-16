package org.springframework.samples.petclinic.mapper;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.data.domain.PageImpl;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.model.Pet;
import org.springframework.samples.petclinic.model.PetType;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.Specialty;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Visit;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.rest.dto.OwnerFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetDto;
import org.springframework.samples.petclinic.rest.dto.PetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.PetTypeDto;
import org.springframework.samples.petclinic.rest.dto.RoleDto;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

class MapperBehaviorTests {

    private final OwnerMapper ownerMapper = Mappers.getMapper(OwnerMapper.class);
    private final PetMapper petMapper = Mappers.getMapper(PetMapper.class);
    private final PetTypeMapper petTypeMapper = Mappers.getMapper(PetTypeMapper.class);
    private final SpecialtyMapper specialtyMapper = Mappers.getMapper(SpecialtyMapper.class);
    private final UserMapper userMapper = Mappers.getMapper(UserMapper.class);
    private final VetMapper vetMapper = Mappers.getMapper(VetMapper.class);
    private final VisitMapper visitMapper = Mappers.getMapper(VisitMapper.class);

    MapperBehaviorTests() {
        ReflectionTestUtils.setField(ownerMapper, "petMapper", petMapper);
        ReflectionTestUtils.setField(vetMapper, "specialtyMapper", specialtyMapper);
    }

    @Test
    void ownerMapperMapsNestedPetsAndPageMetadata() {
        Owner owner = owner("Ada", "Lovelace");
        Pet pet = pet("Milo", 4);
        owner.addPet(pet);

        OwnerDto dto = ownerMapper.toOwnerDto(owner);
        var page = ownerMapper.toOwnerPageDto(new PageImpl<>(List.of(owner)));

        assertThat(dto.getFirstName()).isEqualTo("Ada");
        assertThat(dto.getPets()).singleElement().extracting(PetDto::getName).isEqualTo("Milo");
        assertThat(page.getPage()).isZero();
        assertThat(page.getTotalElements()).isOne();
        assertThat(ownerMapper.toOwnerDto(null)).isNull();
    }

    @Test
    void ownerFieldsMappingIgnoresIdAndAssociations() {
        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setFirstName("Ada");
        fields.setLastName("Lovelace");
        fields.setAddress("1 Main");
        fields.setCity("London");
        fields.setTelephone("1234567890");

        Owner owner = ownerMapper.toOwner(fields);

        assertThat(owner.getId()).isNull();
        assertThat(owner.getPets()).isEmpty();
        assertThat(owner.getFirstName()).isEqualTo("Ada");
    }

    @Test
    void petMapperMapsOwnerIdAndIgnoresFieldsDtoAssociations() {
        Pet pet = pet("Milo", 9);
        Owner owner = new Owner();
        owner.setId(42);
        pet.setOwner(owner);
        pet.setBirthDate(LocalDate.of(2020, 1, 2));
        PetDto dto = petMapper.toPetDto(pet);

        PetFieldsDto fields = new PetFieldsDto();
        fields.setName("New pet");
        fields.setBirthDate(LocalDate.of(2024, 3, 4));
        Pet mappedFields = petMapper.toPet(fields);

        assertThat(dto.getOwnerId()).isEqualTo(42);
        assertThat(dto.getBirthDate()).isEqualTo(LocalDate.of(2020, 1, 2));
        assertThat(mappedFields.getId()).isNull();
        assertThat(mappedFields.getOwner()).isNull();
        assertThat(mappedFields.getVisits()).isEmpty();
    }

    @Test
    void simpleMappersMapValuesAndNulls() {
        PetType type = new PetType();
        type.setId(5);
        type.setName("Dog");
        PetTypeDto typeDto = petTypeMapper.toPetTypeDto(type);

        Specialty specialty = new Specialty();
        specialty.setName("Dentistry");
        SpecialtyDto specialtyDto = specialtyMapper.toSpecialtyDto(specialty);

        assertThat(typeDto.getId()).isEqualTo(5);
        assertThat(typeDto.getName()).isEqualTo("Dog");
        assertThat(specialtyDto.getName()).isEqualTo("Dentistry");
        assertThat(petTypeMapper.toPetType((PetTypeDto) null)).isNull();
        assertThat(specialtyMapper.toSpecialty(null)).isNull();
    }

    @Test
    void visitMapperMapsPetIdInBothDirections() {
        VisitDto dto = new VisitDto();
        dto.setId(3);
        dto.setPetId(8);
        dto.setDate(LocalDate.of(2024, 5, 6));
        dto.setDescription("check");

        Visit visit = visitMapper.toVisit(dto);
        VisitDto roundTrip = visitMapper.toVisitDto(visit);

        assertThat(visit.getId()).isEqualTo(3);
        assertThat(visit.getPet()).isNotNull();
        assertThat(visit.getPet().getId()).isEqualTo(8);
        assertThat(roundTrip.getPetId()).isEqualTo(8);
        assertThat(roundTrip.getDescription()).isEqualTo("check");
    }

    @Test
    void visitFieldsMappingIgnoresIdAndPet() {
        VisitFieldsDto fields = new VisitFieldsDto();
        fields.setDate(LocalDate.of(2024, 5, 6));
        fields.setDescription("check");

        Visit visit = visitMapper.toVisit(fields);

        assertThat(visit.getId()).isNull();
        assertThat(visit.getPet()).isNull();
        assertThat(visit.getDescription()).isEqualTo("check");
    }

    @Test
    void vetMapperMapsSpecialtiesAndCollections() {
        Vet vet = new Vet();
        vet.setFirstName("James");
        vet.setLastName("Carter");
        Specialty specialty = new Specialty();
        specialty.setName("Surgery");
        vet.addSpecialty(specialty);

        VetDto dto = vetMapper.toVetDto(vet);

        assertThat(dto.getFirstName()).isEqualTo("James");
        assertThat(dto.getSpecialties()).singleElement().extracting(SpecialtyDto::getName)
            .isEqualTo("Surgery");
    }

    @Test
    void userMapperMapsRolesWithoutBackReference() {
        User user = new User();
        user.setUsername("alice");
        user.setPassword("secret");
        user.setEnabled(true);
        user.addRole("OWNER_ADMIN");

        UserDto dto = userMapper.toUserDto(user);
        RoleDto roleDto = new RoleDto();
        roleDto.setName("VET_ADMIN");
        Role role = userMapper.toRole(roleDto);

        assertThat(dto.getUsername()).isEqualTo("alice");
        assertThat(dto.getRoles()).singleElement().extracting(RoleDto::getName).isEqualTo("OWNER_ADMIN");
        assertThat(role.getId()).isNull();
        assertThat(role.getUser()).isNull();
    }

    private static Owner owner(String firstName, String lastName) {
        Owner owner = new Owner();
        owner.setFirstName(firstName);
        owner.setLastName(lastName);
        return owner;
    }

    private static Pet pet(String name, int id) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setId(id);
        return pet;
    }
}

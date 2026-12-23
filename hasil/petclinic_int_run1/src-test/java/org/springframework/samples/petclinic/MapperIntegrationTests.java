package org.springframework.samples.petclinic;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.samples.petclinic.mapper.OwnerMapper;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.mapper.PetTypeMapper;
import org.springframework.samples.petclinic.mapper.SpecialtyMapper;
import org.springframework.samples.petclinic.mapper.UserMapper;
import org.springframework.samples.petclinic.mapper.VetMapper;
import org.springframework.samples.petclinic.mapper.VisitMapper;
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
import org.springframework.samples.petclinic.rest.dto.PetTypeFieldsDto;
import org.springframework.samples.petclinic.rest.dto.RoleDto;
import org.springframework.samples.petclinic.rest.dto.SpecialtyDto;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.rest.dto.VetDto;
import org.springframework.samples.petclinic.rest.dto.VisitDto;
import org.springframework.samples.petclinic.rest.dto.VetFieldsDto;
import org.springframework.samples.petclinic.rest.dto.VisitFieldsDto;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:mapper_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=false"
})
class MapperIntegrationTests {

    @Autowired
    private OwnerMapper ownerMapper;

    @Autowired
    private PetMapper petMapper;

    @Autowired
    private PetTypeMapper petTypeMapper;

    @Autowired
    private SpecialtyMapper specialtyMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private VetMapper vetMapper;

    @Autowired
    private VisitMapper visitMapper;

    @Test
    void shouldMapOwnerFieldsPetsAndPagedMetadataInBothDirections() {
        Owner owner = ownerWithPetAndVisit();

        var ownerDto = ownerMapper.toOwnerDto(owner);
        assertThat(ownerDto.getId()).isEqualTo(11);
        assertThat(ownerDto.getFirstName()).isEqualTo("Ada");
        assertThat(ownerDto.getPets()).singleElement()
            .satisfies(petDto -> {
                assertThat(petDto.getName()).isEqualTo("Milo");
                assertThat(petDto.getVisits()).singleElement()
                    .satisfies(visitDto -> assertThat(visitDto.getDescription()).isEqualTo("Checkup"));
            });

        var mappedOwner = ownerMapper.toOwner(ownerDto);
        assertThat(mappedOwner.getId()).isEqualTo(11);
        assertThat(mappedOwner.getFirstName()).isEqualTo("Ada");
        assertThat(mappedOwner.getLastName()).isEqualTo("Lovelace");
        assertThat(mappedOwner.getAddress()).isEqualTo("1 Analytical Engine Way");
        assertThat(mappedOwner.getCity()).isEqualTo("London");
        assertThat(mappedOwner.getTelephone()).isEqualTo("1234567890");
        assertThat(mappedOwner.getPets()).singleElement()
            .satisfies(pet -> assertThat(pet.getOwner().getId()).isEqualTo(11));

        OwnerFieldsDto fields = new OwnerFieldsDto();
        fields.setFirstName("Grace");
        fields.setLastName("Hopper");
        fields.setAddress("1 Navy Way");
        fields.setCity("Arlington");
        fields.setTelephone("1234567890");
        Owner ownerFromFields = ownerMapper.toOwner(fields);
        assertThat(ownerFromFields.getFirstName()).isEqualTo("Grace");
        assertThat(ownerFromFields.getLastName()).isEqualTo("Hopper");
        assertThat(ownerFromFields.getAddress()).isEqualTo("1 Navy Way");
        assertThat(ownerFromFields.getCity()).isEqualTo("Arlington");
        assertThat(ownerFromFields.getTelephone()).isEqualTo("1234567890");
        assertThat(ownerFromFields.getId()).isNull();
        assertThat(ownerFromFields.getPets()).isEmpty();
        OwnerDto ownerDtoWithoutPets = new OwnerDto();
        ownerDtoWithoutPets.setPets(List.of());
        assertThat(ownerMapper.toOwner(ownerDtoWithoutPets).getPets()).isEmpty();
        assertThat(ownerMapper.toOwnerDto(new Owner()).getPets()).isEmpty();

        var page = ownerMapper.toOwnerPageDto(new PageImpl<>(List.of(owner), PageRequest.of(1, 4), 9));
        assertThat(page.getPage()).isEqualTo(1);
        assertThat(page.getSize()).isEqualTo(4);
        assertThat(page.getTotalElements()).isEqualTo(9);
        assertThat(page.getTotalPages()).isEqualTo(3);
        assertThat(page.getContent()).singleElement()
            .satisfies(dto -> assertThat(dto.getId()).isEqualTo(11));
        assertThat(ownerMapper.toOwnerDtoCollection(List.of())).isEmpty();
        assertThat(ownerMapper.toOwners(List.of())).isEmpty();
    }

    @Test
    void shouldMapPetAndPetTypeRelationshipsAndRespectIgnoredFields() {
        Pet pet = ownerWithPetAndVisit().getPets().get(0);
        var petDto = petMapper.toPetDto(pet);
        assertThat(petDto.getId()).isEqualTo(13);
        assertThat(petDto.getOwnerId()).isEqualTo(11);
        assertThat(petDto.getType().getName()).isEqualTo("cat");
        assertThat(petDto.getVisits()).singleElement()
            .satisfies(visitDto -> assertThat(visitDto.getPetId()).isEqualTo(13));

        Pet mappedPet = petMapper.toPet(petDto);
        assertThat(mappedPet.getId()).isEqualTo(13);
        assertThat(mappedPet.getName()).isEqualTo("Milo");
        assertThat(mappedPet.getBirthDate()).isEqualTo(LocalDate.of(2020, 2, 3));
        assertThat(mappedPet.getOwner().getId()).isEqualTo(11);
        assertThat(mappedPet.getType().getId()).isEqualTo(3);
        assertThat(mappedPet.getType().getName()).isEqualTo("cat");
        assertThat(mappedPet.getVisits()).hasSize(1);

        PetFieldsDto petFields = new PetFieldsDto();
        petFields.setName("New pet");
        petFields.setBirthDate(LocalDate.of(2022, 1, 2));
        petFields.setType(petTypeMapper.toPetTypeDto(pet.getType()));
        Pet petFromFields = petMapper.toPet(petFields);
        assertThat(petFromFields.getName()).isEqualTo("New pet");
        assertThat(petFromFields.getId()).isNull();
        assertThat(petFromFields.getOwner()).isNull();
        assertThat(petFromFields.getVisits()).isEmpty();

        PetType type = petTypeMapper.toPetType(petTypeMapper.toPetTypeDto(pet.getType()));
        assertThat(type.getId()).isEqualTo(3);
        assertThat(type.getName()).isEqualTo("cat");
        PetTypeFieldsDto typeFields = petTypeMapper.toPetTypeFieldsDto(type);
        assertThat(typeFields.getName()).isEqualTo("cat");
        assertThat(petTypeMapper.toPetType(new PetTypeFieldsDto()).getId()).isNull();
        assertThat(petTypeMapper.toPetTypeDtos(List.of(type))).singleElement()
            .satisfies(dto -> assertThat(dto.getName()).isEqualTo("cat"));
        assertThat(petMapper.toPetTypeDtos(List.of(type))).singleElement()
            .satisfies(dto -> assertThat(dto.getName()).isEqualTo("cat"));

        Pet petWithoutOwnerOrVisits = new Pet();
        petWithoutOwnerOrVisits.setName("No owner");
        assertThat(petMapper.toPetDto(petWithoutOwnerOrVisits).getOwnerId()).isNull();
        PetDto petDtoWithoutVisits = new PetDto();
        petDtoWithoutVisits.setName("Empty visits");
        petDtoWithoutVisits.setVisits(List.of());
        assertThat(petMapper.toPet(petDtoWithoutVisits).getVisits()).isEmpty();
        assertThat(petMapper.toPetsDto(List.of())).isEmpty();
        assertThat(petMapper.toPets(List.of())).isEmpty();
    }

    @Test
    void shouldMapSpecialtiesAndVetsWithAndWithoutSpecialties() {
        Specialty specialty = new Specialty();
        specialty.setId(5);
        specialty.setName("radiology");
        SpecialtyDto specialtyDto = specialtyMapper.toSpecialtyDto(specialty);
        assertThat(specialtyDto.getId()).isEqualTo(5);
        assertThat(specialtyMapper.toSpecialty(specialtyDto).getName()).isEqualTo("radiology");
        assertThat(specialtyMapper.toSpecialtyDtos(List.of(specialty))).hasSize(1);
        assertThat(specialtyMapper.toSpecialtys(List.of(specialtyDto))).hasSize(1);

        Vet vet = new Vet();
        vet.setId(12);
        vet.setFirstName("Marie");
        vet.setLastName("Curie");
        vet.addSpecialty(specialty);
        var vetDto = vetMapper.toVetDto(vet);
        assertThat(vetDto.getId()).isEqualTo(12);
        assertThat(vetDto.getFirstName()).isEqualTo("Marie");
        assertThat(vetDto.getSpecialties()).singleElement()
            .satisfies(dto -> assertThat(dto.getName()).isEqualTo("radiology"));
        Vet mappedVet = vetMapper.toVet(vetDto);
        assertThat(mappedVet.getId()).isEqualTo(12);
        assertThat(mappedVet.getFirstName()).isEqualTo("Marie");
        assertThat(mappedVet.getLastName()).isEqualTo("Curie");
        assertThat(mappedVet.getSpecialties()).singleElement()
            .satisfies(value -> {
                assertThat(value.getId()).isEqualTo(5);
                assertThat(value.getName()).isEqualTo("radiology");
            });

        VetFieldsDto fields = new VetFieldsDto();
        fields.setFirstName("Katherine");
        fields.setLastName("Johnson");
        fields.setSpecialties(List.of(specialtyDto));
        Vet vetFromFields = vetMapper.toVet(fields);
        assertThat(vetFromFields.getId()).isNull();
        assertThat(vetFromFields.getFirstName()).isEqualTo("Katherine");
        assertThat(vetFromFields.getLastName()).isEqualTo("Johnson");
        assertThat(vetFromFields.getSpecialties()).singleElement()
            .satisfies(mappedSpecialty -> {
                assertThat(mappedSpecialty.getId()).isEqualTo(5);
                assertThat(mappedSpecialty.getName()).isEqualTo("radiology");
            });
        assertThat(vetMapper.toVetDto(new Vet()).getSpecialties()).isEmpty();
        assertThat(vetMapper.toVetDtos(List.of())).isEmpty();
    }

    @Test
    void shouldMapUsersRolesAndVisitsIncludingNullOrEmptyCollections() {
        Role role = new Role();
        role.setId(8);
        role.setName("ROLE_TEST");
        User user = new User();
        user.setUsername("mapper-user");
        user.setPassword("secret");
        user.setEnabled(true);
        user.setRoles(Set.of(role));

        UserDto userDto = userMapper.toUserDto(user);
        assertThat(userDto.getUsername()).isEqualTo("mapper-user");
        assertThat(userDto.getRoles()).singleElement()
            .satisfies(dto -> assertThat(dto.getName()).isEqualTo("ROLE_TEST"));
        assertThat(userMapper.toUser(userDto).getRoles()).singleElement()
            .satisfies(mappedRole -> assertThat(mappedRole.getName()).isEqualTo("ROLE_TEST"));
        assertThat(userMapper.toRole(new RoleDto()).getName()).isNull();
        assertThat(userMapper.toRoles(List.of())).isEmpty();
        assertThat(userMapper.toRoleDtos(List.of(role))).hasSize(1);
        User userWithoutRoles = new User();
        userWithoutRoles.setUsername("no-roles");
        assertThat(userMapper.toUserDto(userWithoutRoles).getRoles()).isNull();
        UserDto userDtoWithoutRoles = new UserDto();
        userDtoWithoutRoles.setUsername("no-roles");
        assertThat(userDtoWithoutRoles.getRoles()).isEmpty();
        assertThat(userMapper.toUser(userDtoWithoutRoles).getRoles()).isEmpty();
        userDtoWithoutRoles.setRoles(null);
        assertThat(userMapper.toUser(userDtoWithoutRoles).getRoles()).isNull();

        Visit visit = new Visit();
        visit.setId(21);
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("Checkup");
        Pet pet = new Pet();
        pet.setId(13);
        visit.setPet(pet);
        var visitDto = visitMapper.toVisitDto(visit);
        assertThat(visitDto.getId()).isEqualTo(21);
        assertThat(visitDto.getDate()).isEqualTo(LocalDate.of(2021, 3, 4));
        assertThat(visitDto.getPetId()).isEqualTo(13);
        Visit mappedVisit = visitMapper.toVisit(visitDto);
        assertThat(mappedVisit.getId()).isEqualTo(21);
        assertThat(mappedVisit.getDate()).isEqualTo(LocalDate.of(2021, 3, 4));
        assertThat(mappedVisit.getPet().getId()).isEqualTo(13);
        Visit visitWithoutPet = new Visit();
        visitWithoutPet.setDescription("No pet");
        assertThat(visitMapper.toVisitDto(visitWithoutPet).getPetId()).isNull();

        VisitFieldsDto fields = new VisitFieldsDto();
        fields.setDate(LocalDate.of(2021, 3, 5));
        fields.setDescription("Follow-up");
        Visit visitFromFields = visitMapper.toVisit(fields);
        assertThat(visitFromFields.getDate()).isEqualTo(LocalDate.of(2021, 3, 5));
        assertThat(visitFromFields.getDescription()).isEqualTo("Follow-up");
        assertThat(visitFromFields.getId()).isNull();
        assertThat(visitFromFields.getPet()).isNull();
        assertThat(visitMapper.toVisitsDto(List.of())).isEmpty();
    }

    @Test
    void shouldHandleNullMapperInputsAndCollections() {
        assertThat(ownerMapper.toOwnerDto(null)).isNull();
        assertThat(ownerMapper.toOwner((OwnerDto) null)).isNull();
        assertThat(ownerMapper.toOwner((OwnerFieldsDto) null)).isNull();
        assertThat(ownerMapper.toOwnerDtoCollection(null)).isNull();
        assertThat(ownerMapper.toOwners(null)).isNull();

        assertThat(petMapper.toPetDto(null)).isNull();
        assertThat(petMapper.toPet((PetDto) null)).isNull();
        assertThat(petMapper.toPet((PetFieldsDto) null)).isNull();
        assertThat(petMapper.toPetsDto(null)).isNull();
        assertThat(petMapper.toPets(null)).isNull();
        assertThat(petMapper.toPetTypeDto(null)).isNull();
        assertThat(petMapper.toPetType(null)).isNull();
        assertThat(petMapper.toPetTypeDtos(null)).isNull();

        assertThat(petTypeMapper.toPetType((PetTypeDto) null)).isNull();
        assertThat(petTypeMapper.toPetType((PetTypeFieldsDto) null)).isNull();
        assertThat(petTypeMapper.toPetTypeDto(null)).isNull();
        assertThat(petTypeMapper.toPetTypeFieldsDto(null)).isNull();
        assertThat(petTypeMapper.toPetTypeDtos(null)).isNull();

        assertThat(specialtyMapper.toSpecialty(null)).isNull();
        assertThat(specialtyMapper.toSpecialtyDto(null)).isNull();
        assertThat(specialtyMapper.toSpecialtyDtos(null)).isNull();
        assertThat(specialtyMapper.toSpecialtys(null)).isNull();

        assertThat(userMapper.toRole(null)).isNull();
        assertThat(userMapper.toRoleDto(null)).isNull();
        assertThat(userMapper.toRoleDtos(null)).isNull();
        assertThat(userMapper.toUser(null)).isNull();
        assertThat(userMapper.toUserDto(null)).isNull();
        assertThat(userMapper.toRoles(null)).isNull();

        assertThat(vetMapper.toVet((VetDto) null)).isNull();
        assertThat(vetMapper.toVet((VetFieldsDto) null)).isNull();
        assertThat(vetMapper.toVetDto(null)).isNull();
        assertThat(vetMapper.toVetDtos(null)).isNull();

        assertThat(visitMapper.toVisit((VisitDto) null)).isNull();
        assertThat(visitMapper.toVisit((VisitFieldsDto) null)).isNull();
        assertThat(visitMapper.toVisitDto(null)).isNull();
        assertThat(visitMapper.toVisitsDto(null)).isNull();
    }

    private Owner ownerWithPetAndVisit() {
        Owner owner = new Owner();
        owner.setId(11);
        owner.setFirstName("Ada");
        owner.setLastName("Lovelace");
        owner.setAddress("1 Analytical Engine Way");
        owner.setCity("London");
        owner.setTelephone("1234567890");

        PetType type = new PetType();
        type.setId(3);
        type.setName("cat");
        Pet pet = new Pet();
        pet.setId(13);
        pet.setName("Milo");
        pet.setBirthDate(LocalDate.of(2020, 2, 3));
        pet.setType(type);
        owner.addPet(pet);

        Visit visit = new Visit();
        visit.setId(21);
        visit.setDate(LocalDate.of(2021, 3, 4));
        visit.setDescription("Checkup");
        pet.addVisit(visit);
        return owner;
    }
}

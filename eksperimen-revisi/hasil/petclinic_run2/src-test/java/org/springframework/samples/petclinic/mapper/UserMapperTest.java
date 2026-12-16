package org.springframework.samples.petclinic.mapper;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.samples.petclinic.model.Role;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.rest.dto.RoleDto;
import org.springframework.samples.petclinic.rest.dto.UserDto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserMapperTest {

    private final UserMapper mapper = Mappers.getMapper(UserMapper.class);

    @Test
    void shouldMapUserAndItsRolesToDto() {
        // Arrange
        User user = new User();
        user.setUsername("alice");
        user.setPassword("secret");
        user.setEnabled(true);
        user.addRole("ROLE_OWNER");
        user.addRole("ROLE_ADMIN");

        // Act
        UserDto dto = this.mapper.toUserDto(user);

        // Assert
        assertEquals("alice", dto.getUsername());
        assertEquals("secret", dto.getPassword());
        assertTrue(dto.getEnabled());
        assertEquals(2, dto.getRoles().size());
        assertEquals(
            java.util.Set.of("ROLE_OWNER", "ROLE_ADMIN"),
            dto.getRoles().stream().map(RoleDto::getName).collect(java.util.stream.Collectors.toSet()));
    }

    @Test
    void shouldMapRoleAndUserDtoCollectionsWithoutPersistedRoleIdentityOrBackReference() {
        // Arrange
        RoleDto roleDto = new RoleDto();
        roleDto.setName("ROLE_ADMIN");
        UserDto userDto = new UserDto();
        userDto.setUsername("bob");
        userDto.setPassword("secret");
        userDto.setEnabled(true);
        userDto.setRoles(List.of(roleDto));

        // Act
        Role role = this.mapper.toRole(roleDto);
        User user = this.mapper.toUser(userDto);
        var roleDtos = this.mapper.toRoleDtos(List.of(role));
        var mappedRoles = this.mapper.toRoles(List.of(roleDto));
        UserDto noRolesDto = new UserDto();
        noRolesDto.setUsername("empty");
        noRolesDto.setRoles(null);
        User noRoles = this.mapper.toUser(noRolesDto);
        User withoutRoles = new User();
        withoutRoles.setUsername("none");
        UserDto dtoWithoutRoles = this.mapper.toUserDto(withoutRoles);

        // Assert
        assertNull(role.getUser());
        assertEquals("ROLE_ADMIN", role.getName());
        assertEquals(1, roleDtos.size());
        assertEquals("ROLE_ADMIN", roleDtos.iterator().next().getName());
        assertEquals("bob", user.getUsername());
        assertEquals("secret", user.getPassword());
        assertEquals(Boolean.TRUE, user.getEnabled());
        assertEquals("ROLE_ADMIN", user.getRoles().iterator().next().getName());
        assertNull(noRoles.getRoles());
        assertNull(dtoWithoutRoles.getRoles());
        assertEquals(List.of(), this.mapper.toRoleDtos(List.of()));
        assertEquals(List.of(), this.mapper.toRoles(List.of()));
        assertNull(this.mapper.toRole(null));
        assertNull(this.mapper.toRoleDto(null));
        assertNull(this.mapper.toRoleDtos(null));
        assertNull(this.mapper.toRoles(null));
        assertNull(this.mapper.toUser(null));
        assertNull(this.mapper.toUserDto(null));
        assertEquals(1, mappedRoles.size());
        assertEquals("ROLE_ADMIN", mappedRoles.iterator().next().getName());
    }
}

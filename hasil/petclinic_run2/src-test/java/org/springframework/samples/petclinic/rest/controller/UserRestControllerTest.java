package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.UserMapper;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.service.UserService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserRestControllerTest {

    private UserService userService;
    private UserMapper userMapper;
    private UserRestController controller;

    @BeforeEach
    void setUp() {
        this.userService = mock(UserService.class);
        this.userMapper = mock(UserMapper.class);
        this.controller = new UserRestController(this.userService, this.userMapper);
    }

    @Test
    void shouldMapSaveAndReturnCreatedUser() {
        // Arrange
        User user = new User();
        UserDto input = new UserDto();
        UserDto output = new UserDto();
        when(this.userMapper.toUser(input)).thenReturn(user);
        when(this.userMapper.toUserDto(user)).thenReturn(output);

        // Act
        var response = this.controller.addUser(input);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(output, response.getBody());
        verify(this.userService).saveUser(user);
    }
}

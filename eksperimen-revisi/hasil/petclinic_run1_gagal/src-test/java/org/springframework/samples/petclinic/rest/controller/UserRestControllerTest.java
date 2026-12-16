package org.springframework.samples.petclinic.rest.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.samples.petclinic.mapper.UserMapper;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.service.UserService;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserRestControllerTest {

    private UserService userService;
    private UserMapper userMapper;
    private UserRestController controller;

    @BeforeEach
    void setUp() {
        userService = mock(UserService.class);
        userMapper = mock(UserMapper.class);
        controller = new UserRestController(userService, userMapper);
    }

    @Test
    void shouldCreateUserAndReturnMappedBody() {
        // Arrange
        UserDto request = new UserDto();
        User user = new User();
        UserDto responseDto = new UserDto();
        when(userMapper.toUser(request)).thenReturn(user);
        when(userMapper.toUserDto(user)).thenReturn(responseDto);

        // Act
        var response = controller.addUser(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(responseDto, response.getBody());
        verify(userService).saveUser(user);
    }
}

package org.springframework.samples.petclinic.rest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.mapper.UserMapper;
import org.springframework.samples.petclinic.model.User;
import org.springframework.samples.petclinic.rest.dto.UserDto;
import org.springframework.samples.petclinic.service.UserService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class UserRestControllerTest {

    @Mock private UserService userService;
    @Mock private UserMapper userMapper;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new UserRestController(userService, userMapper)).build();
    }

    @Test
    void shouldCreateUserAndReturnMappedUser() throws Exception {
        User user = new User();
        when(userMapper.toUser(any(UserDto.class))).thenReturn(user);
        when(userMapper.toUserDto(user)).thenReturn(new UserDto().username("clinic-admin").enabled(true));

        mockMvc.perform(post("/api/users").contentType("application/json")
                .content("""
                    {"username":"clinic-admin","password":"secret","enabled":true,
                     "roles":[{"name":"ROLE_ADMIN"}]}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.username").value("clinic-admin"))
            .andExpect(jsonPath("$.enabled").value(true));

        verify(userMapper).toUser(any(UserDto.class));
        verify(userService).saveUser(user);
        verify(userMapper).toUserDto(user);
    }

    @Test
    void shouldRejectUserWithoutRequiredUsername() throws Exception {
        mockMvc.perform(post("/api/users").contentType("application/json")
                .content("{\"password\":\"secret\",\"enabled\":true,\"roles\":[{\"name\":\"ROLE_ADMIN\"}]}"))
            .andExpect(status().isBadRequest());

        verify(userService, never()).saveUser(any(User.class));
    }
}

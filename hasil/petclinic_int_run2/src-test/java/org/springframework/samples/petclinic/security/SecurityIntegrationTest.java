package org.springframework.samples.petclinic.security;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:petclinic-security;DB_CLOSE_DELAY=-1",
    "petclinic.security.enable=true"
})
@AutoConfigureMockMvc
@ActiveProfiles({"h2", "jdbc"})
@Transactional
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldCreatePasswordEncoderAndSecurityFilterChain() {
        assertNotNull(securityFilterChain);
        String encodedPassword = passwordEncoder.encode("test-password");
        assertNotEquals("test-password", encodedPassword);
        assertTrue(passwordEncoder.matches("test-password", encodedPassword));
    }

    @Test
    void shouldAuthenticateBasicUsersAndEnforceOwnerRoles() throws Exception {
        insertUser("owner-user", "ROLE_OWNER_ADMIN");

        mockMvc.perform(get("/api/owners/1"))
            .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/owners/1").with(httpBasic("owner-user", "secret")))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.firstName").value("George"));
    }

    @Test
    @Tag("suspected-bug")
    void shouldReturnForbiddenForAuthenticatedUserWithoutOwnerRole() throws Exception {
        insertUser("vet-user", "ROLE_VET_ADMIN");

        mockMvc.perform(get("/api/owners/1").with(httpBasic("vet-user", "secret")))
            .andExpect(status().isForbidden());
    }

    private void insertUser(String username, String role) {
        jdbcTemplate.update("INSERT INTO users (username, password, enabled) VALUES (?, ?, ?)",
            username, passwordEncoder.encode("secret"), true);
        jdbcTemplate.update("INSERT INTO roles (username, role) VALUES (?, ?)", username, role);
    }
}

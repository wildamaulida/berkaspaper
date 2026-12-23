package org.springframework.samples.petclinic.security;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "petclinic.security.enable=true",
    "spring.datasource.url=jdbc:h2:mem:security-test;DB_CLOSE_DELAY=-1"
})
@AutoConfigureMockMvc
@Transactional
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private Roles roles;

    @Test
    void shouldRequireBasicAuthenticationAndAuthorizeSeededAdmin() throws Exception {
        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/pettypes").with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());

        String encodedPassword = jdbcTemplate.queryForObject(
            "SELECT password FROM users WHERE username = ?", String.class, "admin");
        assertThat(passwordEncoder.matches("admin", encodedPassword)).isTrue();
        assertThat(roles.OWNER_ADMIN).isEqualTo("ROLE_OWNER_ADMIN");
        assertThat(roles.VET_ADMIN).isEqualTo("ROLE_VET_ADMIN");
        assertThat(roles.ADMIN).isEqualTo("ROLE_ADMIN");
    }

    @Test
    @Tag("suspected-bug")
    void shouldForbidAuthenticatedUserWithoutOwnerAdministrationRole() throws Exception {
        jdbcTemplate.update(
            "INSERT INTO users (username, password, enabled) VALUES (?, ?, ?)",
            "basic-user", passwordEncoder.encode("secret"), true);
        jdbcTemplate.update(
            "INSERT INTO roles (username, role) VALUES (?, ?)",
            "basic-user", "ROLE_OWNER");

        mockMvc.perform(get("/api/owners").with(httpBasic("basic-user", "secret")))
            .andExpect(status().isForbidden());
    }
}

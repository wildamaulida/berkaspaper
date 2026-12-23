package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:security_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "petclinic.security.enable=true"
})
@AutoConfigureMockMvc
class SecurityIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldConfigurePasswordEncoderAndSecurityFilterChain() {
        String encodedPassword = passwordEncoder.encode("integration-password");

        assertThat(passwordEncoder.matches("integration-password", encodedPassword)).isTrue();
        assertThat(passwordEncoder.matches("different-password", encodedPassword)).isFalse();
        assertThat(securityFilterChain).isNotNull();
    }

    @Test
    void shouldRequireAuthenticationForApiRequests() throws Exception {
        mockMvc.perform(get("/api/owners"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void shouldAuthorizeSeededAdminAndRejectInvalidPassword() throws Exception {
        mockMvc.perform(get("/api/owners").with(httpBasic("admin", "admin")))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Franklin")));

        mockMvc.perform(get("/api/owners").with(httpBasic("admin", "wrong-password")))
            .andExpect(status().isUnauthorized());
    }
}

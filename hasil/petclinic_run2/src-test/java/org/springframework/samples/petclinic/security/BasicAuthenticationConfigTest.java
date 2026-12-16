package org.springframework.samples.petclinic.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "petclinic.security.enable=true",
    "spring.datasource.url=jdbc:h2:mem:basic-auth-test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class BasicAuthenticationConfigTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldCreateHttpBasicSecurityAndPasswordEncoder() {
        assertTrue(securityFilterChain.getFilters().stream()
            .anyMatch(BasicAuthenticationFilter.class::isInstance));
        String encodedPassword = passwordEncoder.encode("test-password");
        assertTrue(passwordEncoder.matches("test-password", encodedPassword));
    }
}

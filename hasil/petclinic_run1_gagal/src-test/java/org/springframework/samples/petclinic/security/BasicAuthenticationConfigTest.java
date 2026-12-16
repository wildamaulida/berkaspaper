package org.springframework.samples.petclinic.security;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "spring.jpa.show-sql=false",
    "petclinic.security.enable=true",
    "spring.datasource.url=jdbc:h2:mem:security-test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
@ActiveProfiles({ "h2", "jpa" })
class BasicAuthenticationConfigTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldConfigurePasswordEncoderAndHttpBasicSecurity() {
        // Arrange
        String password = "test-password";
        String encodedPassword = passwordEncoder.encode(password);

        // Act
        boolean passwordMatches = passwordEncoder.matches(password, encodedPassword);
        List<?> filters = securityFilterChain.getFilters();

        // Assert
        assertTrue(passwordMatches);
        assertNotNull(encodedPassword);
        assertTrue(passwordEncoder instanceof BCryptPasswordEncoder);
        assertTrue(filters.stream().anyMatch(BasicAuthenticationFilter.class::isInstance));
    }
}

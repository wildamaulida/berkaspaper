package org.springframework.samples.petclinic.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
    "petclinic.security.enable=false",
    "spring.datasource.url=jdbc:h2:mem:disable-security-test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
})
class DisableSecurityConfigTest {

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldCreatePermissiveSecurityChainWithoutBasicAuthentication() {
        assertTrue(securityFilterChain.getFilters().stream()
            .anyMatch(AuthorizationFilter.class::isInstance));
        assertFalse(securityFilterChain.getFilters().stream()
            .anyMatch(BasicAuthenticationFilter.class::isInstance));
    }
}

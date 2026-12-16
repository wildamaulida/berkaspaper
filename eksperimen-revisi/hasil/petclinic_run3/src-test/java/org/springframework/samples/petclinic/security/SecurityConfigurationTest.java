package org.springframework.samples.petclinic.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.RETURNS_SELF;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.ApplicationContext;

@SpringBootTest(properties = {
    "petclinic.security.enable=true",
    "spring.datasource.url=jdbc:h2:mem:petclinic_security;DB_CLOSE_DELAY=-1"
})
class SecurityConfigurationTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldReturnBuiltBasicAuthenticationFilterChain() throws Exception {
        HttpSecurity http = mock(HttpSecurity.class, RETURNS_SELF);
        DefaultSecurityFilterChain expected = mock(DefaultSecurityFilterChain.class);
        when(http.build()).thenReturn(expected);

        SecurityFilterChain actual = new BasicAuthenticationConfig().filterChain(http);

        assertThat(actual).isSameAs(expected);
        verify(http).build();
    }

    @Test
    void shouldReturnBuiltDisabledSecurityFilterChain() throws Exception {
        HttpSecurity http = mock(HttpSecurity.class, RETURNS_SELF);
        DefaultSecurityFilterChain expected = mock(DefaultSecurityFilterChain.class);
        when(http.build()).thenReturn(expected);

        SecurityFilterChain actual = new DisableSecurityConfig().filterChain(http);

        assertThat(actual).isSameAs(expected);
        verify(http).build();
    }

    @Test
    void shouldCreateBasicAuthenticationAndPasswordEncodingBeans() {
        assertThat(new BasicAuthenticationConfig().passwordEncoder()).isExactlyInstanceOf(BCryptPasswordEncoder.class);
        String encodedPassword = passwordEncoder.encode("test-password");

        assertThat(passwordEncoder).isInstanceOf(BCryptPasswordEncoder.class);
        assertThat(encodedPassword).isNotEqualTo("test-password");
        assertThat(passwordEncoder.matches("test-password", encodedPassword)).isTrue();
        assertThat(securityFilterChain).isNotNull();
        assertThat(securityFilterChain.getFilters()).anyMatch(BasicAuthenticationFilter.class::isInstance)
            .noneMatch(CsrfFilter.class::isInstance);
        assertThat(applicationContext.getBeanNamesForType(SecurityFilterChain.class)).containsExactly("filterChain");
        assertThat(applicationContext.getBean(BasicAuthenticationConfig.class)).isNotNull();
    }
}

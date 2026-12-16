package org.springframework.samples.petclinic;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mockStatic;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CsrfFilter;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic_mapper;DB_CLOSE_DELAY=-1")
class PetClinicApplicationTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldRegisterApplicationAndOpenApiComponents() {
        assertThat(applicationContext.getBean(PetClinicApplication.class)).isNotNull();
        assertThat(applicationContext.getBean(OpenAPI.class).getInfo().getTitle())
            .isEqualTo("REST Petclinic backend API documentation");
        assertThat(securityFilterChain.getFilters()).noneMatch(BasicAuthenticationFilter.class::isInstance)
            .noneMatch(CsrfFilter.class::isInstance);
        assertThat(applicationContext.getBeanNamesForType(SecurityFilterChain.class)).containsExactly("filterChain");
    }

    @Test
    void shouldDelegateMainArgumentsToSpringApplication() {
        String[] arguments = {"--spring.main.web-application-type=none"};

        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            PetClinicApplication.main(arguments);

            springApplication.verify(() -> SpringApplication.run(PetClinicApplication.class, arguments));
        }
    }
}

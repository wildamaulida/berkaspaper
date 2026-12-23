package org.springframework.samples.petclinic;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.samples.petclinic.mapper.OwnerMapper;
import org.springframework.samples.petclinic.model.Owner;
import org.springframework.samples.petclinic.rest.validation.PetAgeValidation;
import org.springframework.samples.petclinic.rest.dto.OwnerDto;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.containsInAnyOrder;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationIntegrationTest {

    private static class ValidationProbe {
        @PetAgeValidation
        private final LocalDate birthDate = LocalDate.of(2000, 1, 1);
    }

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private OpenAPI openAPI;

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private OwnerMapper ownerMapper;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private Validator validator;

    @Test
    void shouldCreateApplicationAndPersistenceBeans() {
        assertThat(applicationContext.getBean(ClinicService.class)).isSameAs(clinicService);
        assertThat(applicationContext.getBean(PetClinicApplication.class)).isNotNull();
        assertThat(applicationContext.getBean(org.springframework.samples.petclinic.config.SwaggerConfig.class))
            .isNotNull();
        assertThat(clinicService.findOwnerById(1).getLastName()).isEqualTo("Franklin");
    }

    @Test
    void shouldExposeConfiguredOpenApiMetadata() {
        assertThat(openAPI.getComponents()).isNotNull();
        assertThat(openAPI.getInfo().getTitle()).isEqualTo("REST Petclinic backend API documentation");
        assertThat(openAPI.getInfo().getVersion()).isEqualTo("1.0");
        assertThat(openAPI.getInfo().getTermsOfService())
            .isEqualTo("https://github.com/spring-petclinic/spring-petclinic-rest/blob/master/terms.txt");
        assertThat(openAPI.getInfo().getContact().getName()).isEqualTo("Vitaliy Fedoriv");
        assertThat(openAPI.getInfo().getContact().getEmail()).isEqualTo("vitaliy.fedoriv@gmail.com");
        assertThat(openAPI.getInfo().getContact().getUrl())
            .isEqualTo("https://github.com/spring-petclinic/spring-petclinic-rest");
        assertThat(openAPI.getInfo().getLicense().getName()).isEqualTo("Apache 2.0");
        assertThat(openAPI.getInfo().getLicense().getUrl())
            .isEqualTo("http://www.apache.org/licenses/LICENSE-2.0");
        assertThat(openAPI.getInfo().getLicense().getExtensions()).isEmpty();
    }

    @Test
    void shouldMapPersistedOwnerToRestDto() {
        Owner owner = clinicService.findOwnerById(1);

        OwnerDto ownerDto = ownerMapper.toOwnerDto(owner);

        assertThat(ownerDto.getId()).isEqualTo(1);
        assertThat(ownerDto.getFirstName()).isEqualTo("George");
        assertThat(ownerDto.getLastName()).isEqualTo("Franklin");
    }

    @Test
    void shouldServeSeededPetTypesOverHttp() throws Exception {
        mockMvc.perform(get("/api/pettypes"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[*].name").value(containsInAnyOrder(
                "bird", "cat", "dog", "hamster", "lizard", "snake")));
    }

    @Test
    void shouldValidateBirthDateThroughSpringValidator() {
        Set<ConstraintViolation<ValidationProbe>> violations = validator.validate(new ValidationProbe());

        assertThat(violations).isEmpty();
    }
}

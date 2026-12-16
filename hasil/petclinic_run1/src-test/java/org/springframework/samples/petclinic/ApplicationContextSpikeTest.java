package org.springframework.samples.petclinic;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.mapper.PetMapper;
import org.springframework.samples.petclinic.repository.PetTypeRepository;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(properties = "spring.jpa.show-sql=false")
@ActiveProfiles({"h2", "jpa"})
class ApplicationContextSpikeTest {

    @Autowired
    private OpenAPI openAPI;

    @Autowired
    private PetMapper petMapper;

    @Autowired
    private PetTypeRepository petTypeRepository;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void shouldLoadApplicationConfigurationMapperAndJpaRepository() {
        // Arrange is performed by Spring's application context.

        // Act
        String apiTitle = openAPI.getInfo().getTitle();
        String seededPetType = petTypeRepository.findById(1).getName();

        // Assert
        assertEquals("REST Petclinic backend API documentation", apiTitle);
        assertEquals("1.0", openAPI.getInfo().getVersion());
        assertEquals("https://github.com/spring-petclinic/spring-petclinic-rest/blob/master/terms.txt",
            openAPI.getInfo().getTermsOfService());
        assertEquals("Vitaliy Fedoriv", openAPI.getInfo().getContact().getName());
        assertEquals("vitaliy.fedoriv@gmail.com", openAPI.getInfo().getContact().getEmail());
        assertEquals("https://github.com/spring-petclinic/spring-petclinic-rest",
            openAPI.getInfo().getContact().getUrl());
        assertEquals("Apache 2.0", openAPI.getInfo().getLicense().getName());
        assertEquals("http://www.apache.org/licenses/LICENSE-2.0",
            openAPI.getInfo().getLicense().getUrl());
        assertNotNull(openAPI.getComponents());
        assertEquals("cat", seededPetType);
        assertNotNull(petMapper);
        assertNotNull(securityFilterChain);
    }
}

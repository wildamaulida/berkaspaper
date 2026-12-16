package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mockStatic;

@SpringBootTest
class PetClinicApplicationTest {

    @Autowired
    private PetClinicApplication application;

    @Test
    void shouldCreateApplicationComponent() {
        assertNotNull(application);
    }

    @Test
    void shouldPassArgumentsToSpringApplication() {
        String[] args = {"--server.port=0"};

        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            PetClinicApplication.main(args);

            springApplication.verify(() -> SpringApplication.run(PetClinicApplication.class, args));
        }
    }
}

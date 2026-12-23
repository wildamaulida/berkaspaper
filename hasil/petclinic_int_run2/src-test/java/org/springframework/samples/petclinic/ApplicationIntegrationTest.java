package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.samples.petclinic.service.ClinicService;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:petclinic-application-test;DB_CLOSE_DELAY=-1")
@ActiveProfiles({"h2", "jdbc"})
class ApplicationIntegrationTest {

    @Test
    void shouldStartTheApplicationEntrypointAndInitializeItsDatabase() throws Exception {
        PetClinicApplication.main(new String[] {
            "--spring.main.banner-mode=off",
            "--spring.profiles.active=h2,jdbc",
            "--spring.datasource.url=jdbc:h2:mem:petclinic-main-entrypoint;DB_CLOSE_DELAY=-1",
            "--spring.sql.init.mode=always",
            "--petclinic.security.enable=false",
            "--server.port=0",
            "--test.application-context-capture=true"
        });

        ConfigurableApplicationContext mainContext = ApplicationContextCapture.getCapturedContext();
        assertNotNull(mainContext);
        try {
            assertTrue(mainContext.isActive());
            assertEquals(10, mainContext.getBean(ClinicService.class).findAllOwners().size());
        } finally {
            mainContext.close();
            ApplicationContextCapture.clear();
        }
    }
}

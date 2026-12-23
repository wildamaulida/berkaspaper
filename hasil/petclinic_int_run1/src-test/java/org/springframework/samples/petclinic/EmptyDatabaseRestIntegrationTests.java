package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.profiles.active=h2,spring-data-jpa",
    "spring.datasource.url=jdbc:h2:mem:empty_rest_integration;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
    "spring.sql.init.data-locations=optional:classpath:/db/h2/no-seed-data.sql",
    "petclinic.security.enable=false"
})
@AutoConfigureMockMvc
class EmptyDatabaseRestIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnNotFoundForEmptyResourceCollections() throws Exception {
        for (String endpoint : new String[] {
            "/api/owners",
            "/api/pets",
            "/api/pettypes",
            "/api/specialties",
            "/api/vets",
            "/api/visits"
        }) {
            mockMvc.perform(get(endpoint))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
        }
    }
}

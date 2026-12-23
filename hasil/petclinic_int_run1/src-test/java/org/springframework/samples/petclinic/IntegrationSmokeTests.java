package org.springframework.samples.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.samples.petclinic.repository.VetRepository;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class IntegrationSmokeTests {

    @Autowired
    private VetRepository vetRepository;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldLoadApplicationAndReadSeededVetsFromDatabase() {
        assertThat(vetRepository.findAll())
            .extracting(vet -> vet.getLastName())
            .contains("Carter", "Leary", "Douglas", "Ortega", "Stevens", "Jenkins");
    }

    @Test
    void shouldReturnSeededVetsOverHttp() throws Exception {
        mockMvc.perform(get("/api/vets"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith("application/json"))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Carter")));
    }
}

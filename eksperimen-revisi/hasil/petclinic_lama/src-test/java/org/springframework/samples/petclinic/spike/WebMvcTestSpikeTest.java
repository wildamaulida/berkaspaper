package org.springframework.samples.petclinic.spike;

import org.junit.jupiter.api.Test;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.rest.controller.RootRestController;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(properties = "petclinic.security.enable=false", controllers = RootRestController.class)
@AutoConfigureMockMvc(addFilters = false)
class WebMvcTestSpikeTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRedirectToSwaggerInWebMvcSlice() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/swagger-ui/index.html"));
    }
}

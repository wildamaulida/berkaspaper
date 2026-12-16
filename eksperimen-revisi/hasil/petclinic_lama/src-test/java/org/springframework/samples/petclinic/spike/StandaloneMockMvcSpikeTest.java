package org.springframework.samples.petclinic.spike;

import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.rest.controller.RootRestController;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class StandaloneMockMvcSpikeTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        RootRestController controller = new RootRestController();
        ReflectionTestUtils.setField(controller, "servletContextPath", "");
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldRedirectToSwagger() throws Exception {
        var result = mockMvc.perform(get("/"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/swagger-ui/index.html"))
            .andReturn();

        assertThat(result.getResponse().getStatus()).isEqualTo(HttpServletResponse.SC_MOVED_TEMPORARILY);
    }
}

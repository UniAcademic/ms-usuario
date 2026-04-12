package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.config.TestsConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = StatusController.class
        //excludeAutoConfiguration = { SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class }
)
@Import(TestsConfiguration.class)
public class StatusControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testStatusController() throws Exception{
        this.mockMvc.perform(get("/api/v1/status")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}

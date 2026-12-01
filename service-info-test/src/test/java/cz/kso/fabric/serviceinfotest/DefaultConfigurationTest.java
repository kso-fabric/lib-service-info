package cz.kso.fabric.serviceinfotest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DefaultConfigurationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldExposeDefaultEndpoint() throws Exception {
        mockMvc.perform(get("/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Service Info Test"))
                .andExpect(jsonPath("$.version").isNotEmpty())
                .andExpect(jsonPath("$.apiVersion").value("1.2.3"))
                .andExpect(jsonPath("$.buildTime").isNotEmpty())
                .andExpect(jsonPath("$.commit").exists());
    }
}

package cz.kso.fabric.serviceinfotest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "cz.kso.fabric.service-info.path=/custom-info"
})
@AutoConfigureMockMvc
class CustomPathTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldExposeCustomEndpoint() throws Exception {
        mockMvc.perform(get("/custom-info"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldNotExposeDefaultEndpoint() throws Exception {
        mockMvc.perform(get("/info"))
                .andExpect(status().isNotFound());
    }
}

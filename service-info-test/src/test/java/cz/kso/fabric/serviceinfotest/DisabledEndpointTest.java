package cz.kso.fabric.serviceinfotest;

import cz.kso.fabric.serviceinfo.ServiceInfoController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "cz.kso.fabric.service-info.enabled=false"
})
@AutoConfigureMockMvc
class DisabledEndpointTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ApplicationContext context;

    @Test
    void shouldNotExposeEndpoint() throws Exception {
        mockMvc.perform(get("/info"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldNotRegisterController() {
        assertTrue(context.getBeansOfType(ServiceInfoController.class)
                           .isEmpty());
    }
}

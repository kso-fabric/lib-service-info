package cz.kso.fabric.serviceinfo;

import org.springframework.core.io.ClassPathResource;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class ServiceInfoService {

    private final Revision revision;

    public ServiceInfoService() {
        var resource = new ClassPathResource(".revision");

        try (var input = resource.getInputStream()) {
            this.revision = new ObjectMapper()
                    .readValue(input, Revision.class);
        } catch (IOException | JacksonException e) {
            throw new IllegalStateException("Unable to load revision metadata", e);
        }
    }

    public Revision getRevision() {
        return revision;
    }
}

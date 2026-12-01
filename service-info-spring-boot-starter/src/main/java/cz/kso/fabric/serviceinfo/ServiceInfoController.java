package cz.kso.fabric.serviceinfo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceInfoController {

    private final ServiceInfoService service;

    public ServiceInfoController(ServiceInfoService service) {
        this.service = service;
    }

    @GetMapping("${cz.kso.fabric.service-info.path:/info}")
    public Revision getInfo() {
        return service.getRevision();
    }
}

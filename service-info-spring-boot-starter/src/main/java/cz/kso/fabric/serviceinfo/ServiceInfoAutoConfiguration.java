package cz.kso.fabric.serviceinfo;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnWebApplication(
        type = ConditionalOnWebApplication.Type.SERVLET
)
@ConditionalOnProperty(
        prefix = "cz.kso.fabric.service-info",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true
)
public class ServiceInfoAutoConfiguration {

    @Bean
    public ServiceInfoService serviceInfoService() {
        return new ServiceInfoService();
    }

    @Bean
    public ServiceInfoController serviceInfoController(
            ServiceInfoService service
    ) {
        return new ServiceInfoController(service);
    }
}

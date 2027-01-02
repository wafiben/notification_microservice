
package project.notification.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;

@Configuration
public class SwaggerConfig {

    private static final String TITLE = "Notification Service";
    private static final String DESCRIPTION = "Notification Microservice";

    @Value("${APP_URL:http://localhost:8085}")
    private String appUrl;

    @Bean
    public OpenAPI notificationOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title(TITLE)
                        .description(DESCRIPTION)
                        .version("1.0.0"))
                .servers(List.of(
                        new Server()
                                .url(appUrl)
                                .description("Development Server")
                ));
    }
}

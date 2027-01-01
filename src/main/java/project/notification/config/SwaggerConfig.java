package project.notification.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

import java.beans.BeanProperty;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiGatewayOpenAPI() {
        return new OpenAPI()
                .info(new ProcessHandle.Info() {
                    public BeanProperty title(String s) {
                        return null;
                    }

                    @Override
                    public Optional<String> command() {
                        return Optional.empty();
                    }

                    @Override
                    public Optional<String> commandLine() {
                        return Optional.empty();
                    }

                    @Override
                    public Optional<String[]> arguments() {
                        return Optional.empty();
                    }

                    @Override
                    public Optional<Instant> startInstant() {
                        return Optional.empty();
                    }

                    @Override
                    public Optional<Duration> totalCpuDuration() {
                        return Optional.empty();
                    }

                    @Override
                    public Optional<String> user() {
                        return Optional.empty();
                    }
                }
                        .title("notification  Service")
                        .description("Microservice notification")
                        .version("1.0.0"))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8085")
                                .description("Development Server")
                ));
    }
}

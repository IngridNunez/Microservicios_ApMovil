package com.Usuario_Backend.Usuario_Backend.Config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI usuarioBackendOpenApi() {
        return new OpenAPI()
                .components(new Components())
                .info(new Info()
                        .title("API Usuarios - Usuario_Backend")
                        .description("API para gestionar usuarios")
                        .version("v1.0.0")
                        .contact(new Contact().name("Equipo").email("soporte@example.com"))
                        .license(new License().name("MIT").url("https://opensource.org/licenses/MIT"))
                );
    }
}
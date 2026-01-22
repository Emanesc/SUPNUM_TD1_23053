package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI serverManagementOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Server Management API")
                        .description("API REST pour la gestion et le monitoring des serveurs dans un data center. " +
                                "Cette API permet de créer, lister, renommer, démarrer, arrêter et supprimer des serveurs.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Support Technique")
                                .email("support@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}


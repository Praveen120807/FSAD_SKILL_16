package com.example.studentcrud.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI studentCrudOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student CRUD API")
                        .description("Spring Boot REST APIs for managing students with full Swagger documentation")
                        .version("v1.0")
                        .contact(new Contact().name("FSAD Team").email("team@example.com"))
                        .license(new License().name("Educational Use")));
    }
}

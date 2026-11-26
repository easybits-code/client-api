package com.easybits.clientapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Client Registration API")
                        .version("1.0.2")
                        .description("RESTful API for managing clients with address(es), validated Brazilian Tax ID (CPF), contact phone, email, and WhatsApp flag.")
                        .contact(new Contact()
                                .name("API Engineering Team")
                                .email("easybits.consultoria@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}

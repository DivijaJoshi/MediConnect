package com.healthcare.appointment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI configuration for the healthcare appointment system.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
@Configuration
public class SwaggerConfig {

    /**
     * Configures OpenAPI documentation.
     * 
     * @return OpenAPI configuration
     */
    @Bean
    public OpenAPI healthcareAppointmentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Healthcare Appointment System API")
                        .description("REST API for managing healthcare appointments")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Healthcare Team")
                                .email("support@healthcare.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
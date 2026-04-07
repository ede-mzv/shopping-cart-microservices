package com.shoppingcart.products.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI configuration that defines the metadata shown in Swagger UI.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI productsServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Products Service API")
                        .description("Microservice that acts as a proxy to FakeStoreAPI "
                                + "to provide product information for the shopping cart system.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Shopping Cart Team")
                                .email("team@shoppingcart.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
package com.cms.ltchpricer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ltchPricerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("LTCH Pricer API")
                        .description("Long-Term Care Hospital Prospective Payment System (LTCH PPS) Pricer API. "
                                + "Provides pricing calculations and reference data lookups based on CMS LTCH PPS rules.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("CMS LTCH Pricer Team"))
                        .license(new License()
                                .name("Public Domain")));
    }
}

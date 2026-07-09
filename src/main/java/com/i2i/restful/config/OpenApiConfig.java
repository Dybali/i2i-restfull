package com.i2i.restful.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customerOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("i2i Academy Customer API")
                        .description("RESTful Customer management API with Oracle XE integration")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("i2i Academy")
                                .email("academy@i2i.com.tr")));
    }
}

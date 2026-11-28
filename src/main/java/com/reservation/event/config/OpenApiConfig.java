package com.reservation.event.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI hotelActivitiesOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hotel Activities Booking API")
                        .version("v1")
                        .description("REST API за резервации на хотелски активности: "
                                + "хотели, каталог с активности, гости с код за достъп и резервации."));
    }
}

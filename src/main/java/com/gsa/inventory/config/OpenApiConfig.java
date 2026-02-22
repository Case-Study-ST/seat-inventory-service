package com.gsa.inventory.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI seatInventoryApi() {

        return new OpenAPI()
                .info(apiInfo())
                .servers(serverList());
    }

    private Info apiInfo() {
        return new Info()
                .title("Seat Inventory Service API")
                .version("v1.0.0")
                .description("""
                        Persistent seat inventory management service.
                        
                        • Atomic seat booking using MongoDB array filters
                        • Dynamic row category mapping (Premium, Gold, etc.)
                        • Concurrency-safe seat state updates
                        • Designed for high-scale booking platforms
                        """)
                .contact(new Contact()
                        .name("Platform Engineering Team")
                        .email("support@gsa.com")
                        .url("https://gsa.com"))
                .license(new License()
                        .name("Proprietary License")
                        .url("https://gsa.com/license"));
    }

    private List<Server> serverList() {
        return List.of(
                new Server()
                        .url("http://localhost:8085")
                        .description("Local Development Environment"),
                new Server()
                        .url("https://api.gsa.com")
                        .description("Production Environment")
        );
    }
}

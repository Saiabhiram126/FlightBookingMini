package com.example.flightbooking;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@Slf4j
@SpringBootApplication
public class FlightBookingApplication {

    public static void main(String[] args) {
        log.info("Starting Flight Booking Application...");
        SpringApplication.run(FlightBookingApplication.class, args);
        log.info("Flight Booking Application started successfully!");
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Flight Booking System API")
                        .version("1.0.0")
                        .description("A comprehensive REST API for flight booking, passenger management, and reservation system")
                        .contact(new Contact()
                                .name("Flight Booking Support")
                                .email("support@flightbooking.com")
                                .url("https://flightbooking.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}

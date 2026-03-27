package com.example.flightbooking.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ApplicationStartupListener {

    @EventListener
    public void onApplicationEvent(ContextRefreshedEvent event) {
        String separator = "=".repeat(80);
        log.info(separator);
        log.info("Flight Booking System - Started Successfully");
        log.info("Application is ready to accept requests");
        log.info("Swagger UI available at: http://localhost:8080/swagger-ui.html");
        log.info("API Documentation: http://localhost:8080/api/v1/api-docs");
        log.info(separator);
    }
}

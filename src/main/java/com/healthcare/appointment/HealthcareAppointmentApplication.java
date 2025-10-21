package com.healthcare.appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.healthcare.appointment")
public class HealthcareAppointmentApplication {
    public static void main(String[] args) {
        SpringApplication.run(HealthcareAppointmentApplication.class, args);
    }
}
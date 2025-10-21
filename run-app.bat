@echo off
echo Starting Healthcare Appointment System...
echo.
echo Prerequisites:
echo 1. MongoDB should be running on localhost:27017
echo 2. Java 17+ should be installed
echo.

REM Try different ways to run the application
if exist mvnw.cmd (
    echo Using Maven wrapper...
    mvnw.cmd spring-boot:run
) else if exist mvn (
    echo Using Maven...
    mvn spring-boot:run
) else (
    echo Maven not found. Please install Maven or use your IDE to run the application.
    echo.
    echo To run in IDE:
    echo 1. Open the project in Spring Tool Suite or IntelliJ IDEA
    echo 2. Right-click on HealthcareAppointmentApplication.java
    echo 3. Select "Run As" -> "Spring Boot App"
    echo.
    echo After starting, access:
    echo - Swagger UI: http://localhost:8080/swagger-ui.html
    echo - Health Check: http://localhost:8080/actuator/health
    pause
)
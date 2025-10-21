@echo off
echo Starting Healthcare Appointment System...
echo.

REM Set JAVA_HOME to the correct path
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-24.0.0.36-hotspot"

REM Add Java to PATH
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Java Home: %JAVA_HOME%
echo.

REM Check if MongoDB is needed
echo Make sure MongoDB is running on localhost:27017
echo.

REM Run the application
java -jar target\*.jar 2>nul || (
    echo Jar file not found. Trying to compile and run...
    echo.
    
    REM Try to run with Maven wrapper
    if exist mvnw.cmd (
        mvnw.cmd clean compile spring-boot:run
    ) else (
        echo Please use your IDE to run the application:
        echo 1. Open project in Spring Tool Suite or IntelliJ IDEA
        echo 2. Right-click HealthcareAppointmentApplication.java
        echo 3. Select "Run As" -^> "Spring Boot App"
        echo.
        echo After starting, access Swagger UI at:
        echo http://localhost:8080/swagger-ui.html
        pause
    )
)
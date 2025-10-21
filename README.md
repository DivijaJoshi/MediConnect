# Healthcare Appointment Scheduling System

A full-stack healthcare appointment scheduling application built with Java Spring Boot and MongoDB.

## Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data MongoDB**
- **Maven**
- **MongoDB**
- **JUnit 5** (for testing)

## Project Structure

```
src/
├── main/
│   ├── java/com/healthcare/appointment/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST API controllers
│   │   ├── service/         # Business logic layer
│   │   ├── repository/      # Data access layer
│   │   ├── model/           # Entity classes
│   │   └── HealthcareAppointmentApplication.java
│   └── resources/
│       ├── application.yml  # Main configuration
│       ├── application-dev.yml
│       └── application-prod.yml
└── test/                    # Unit tests
```

## Prerequisites

1. **Java 17** or higher
2. **Maven 3.6+**
3. **MongoDB 4.4+** running on localhost:27017

## Setup Instructions

### 1. Clone and Setup
```bash
cd healthcare-appointment-system
mvn clean install
```

### 2. Start MongoDB
Ensure MongoDB is running:
```bash
mongod --dbpath /path/to/your/db
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

### 4. Access the API
- Base URL: `http://localhost:8080/api/appointments`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- Health Check: `http://localhost:8080/actuator/health`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/appointments` | Create appointment |
| GET | `/api/appointments` | Get all appointments |
| GET | `/api/appointments/{id}` | Get appointment by ID |
| PUT | `/api/appointments/{id}` | Update appointment |
| DELETE | `/api/appointments/{id}` | Delete appointment |
| GET | `/api/appointments/patient/{patientId}` | Get patient appointments |
| GET | `/api/appointments/doctor/{doctorId}` | Get doctor appointments |
| GET | `/api/appointments/status/{status}` | Get appointments by status |
| PATCH | `/api/appointments/{id}/cancel` | Cancel appointment |
| PATCH | `/api/appointments/{id}/cancel-with-reason` | Cancel appointment with reason |

## Sample API Usage

### Create Appointment
```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "patientId": "patient123",
    "doctorId": "doctor456",
    "appointmentDateTime": "2024-12-25T10:00:00",
    "notes": "Regular checkup"
  }'
```

### Get All Appointments
```bash
curl -X GET http://localhost:8080/api/appointments
```

## Testing

Run unit tests:
```bash
mvn test
```

## Key Features

- ✅ Complete CRUD operations for appointments
- ✅ MongoDB integration with Spring Data
- ✅ RESTful API design
- ✅ Input validation
- ✅ Error handling
- ✅ Comprehensive Java documentation
- ✅ Unit tests
- ✅ Environment-specific configurations

## Documentation

- **Swagger UI**: `http://localhost:8080/swagger-ui.html` (Interactive API documentation)
- See `API_DOCUMENTATION.md` for detailed API documentation
- See `SWAGGER_GUIDE.md` for Swagger usage examples
- Java documentation is included in all classes

## Environment Profiles

- **dev**: Development environment (default)
- **prod**: Production environment

Switch profiles using:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```
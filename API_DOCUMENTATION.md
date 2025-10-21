# Healthcare Appointment System API Documentation

## Overview
This document provides comprehensive information about the Healthcare Appointment Scheduling System REST API endpoints.

## Base URL
```
http://localhost:8080/api/appointments
```

## API Endpoints

### 1. Create Appointment
- **Method**: POST
- **URL**: `/api/appointments`
- **Description**: Creates a new healthcare appointment
- **Request Body**:
```json
{
  "patientId": "patient123",
  "doctorId": "doctor456",
  "appointmentDateTime": "2024-12-25T10:00:00",
  "notes": "Regular checkup"
}
```
- **Response**: 201 Created
```json
{
  "id": "generated-id",
  "patientId": "patient123",
  "doctorId": "doctor456",
  "appointmentDateTime": "2024-12-25T10:00:00",
  "status": "SCHEDULED",
  "notes": "Regular checkup"
}
```

### 2. Get All Appointments
- **Method**: GET
- **URL**: `/api/appointments`
- **Description**: Retrieves all appointments
- **Response**: 200 OK
```json
[
  {
    "id": "1",
    "patientId": "patient123",
    "doctorId": "doctor456",
    "appointmentDateTime": "2024-12-25T10:00:00",
    "status": "SCHEDULED",
    "notes": "Regular checkup"
  }
]
```

### 3. Get Appointment by ID
- **Method**: GET
- **URL**: `/api/appointments/{id}`
- **Description**: Retrieves a specific appointment by ID
- **Response**: 200 OK or 404 Not Found

### 4. Update Appointment
- **Method**: PUT
- **URL**: `/api/appointments/{id}`
- **Description**: Updates an existing appointment
- **Response**: 200 OK or 404 Not Found

### 5. Delete Appointment
- **Method**: DELETE
- **URL**: `/api/appointments/{id}`
- **Description**: Deletes an appointment
- **Response**: 204 No Content or 404 Not Found

### 6. Get Appointments by Patient
- **Method**: GET
- **URL**: `/api/appointments/patient/{patientId}`
- **Description**: Retrieves all appointments for a specific patient

### 7. Get Appointments by Doctor
- **Method**: GET
- **URL**: `/api/appointments/doctor/{doctorId}`
- **Description**: Retrieves all appointments for a specific doctor

### 8. Get Appointments by Status
- **Method**: GET
- **URL**: `/api/appointments/status/{status}`
- **Description**: Retrieves appointments by status (SCHEDULED, COMPLETED, CANCELLED)

### 9. Cancel Appointment
- **Method**: PATCH
- **URL**: `/api/appointments/{id}/cancel`
- **Description**: Cancels an appointment by setting status to CANCELLED

## Status Codes
- **200 OK**: Request successful
- **201 Created**: Resource created successfully
- **204 No Content**: Resource deleted successfully
- **400 Bad Request**: Invalid request data
- **404 Not Found**: Resource not found
- **500 Internal Server Error**: Server error

## Data Models

### Appointment Model
```json
{
  "id": "string",
  "patientId": "string (required)",
  "doctorId": "string (required)",
  "appointmentDateTime": "datetime (required)",
  "status": "string (required)",
  "notes": "string (optional)"
}
```

### Valid Status Values
- SCHEDULED
- COMPLETED
- CANCELLED
- RESCHEDULED
# Swagger API Documentation Guide

## Access URLs

After starting the application, access Swagger UI at:
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **API Docs JSON**: `http://localhost:8080/v3/api-docs`

## Sample Request Bodies for CRUD Operations

### 1. Create Appointment (POST /api/appointments)

```json
{
  "patientId": "patient123",
  "doctorId": "doctor456",
  "appointmentDateTime": "2024-12-25T10:00:00",
  "notes": "Regular checkup appointment"
}
```

### 2. Update Appointment (PUT /api/appointments/{id})

```json
{
  "patientId": "patient123",
  "doctorId": "doctor456",
  "appointmentDateTime": "2024-12-25T14:00:00",
  "status": "SCHEDULED",
  "notes": "Updated appointment time",
  "cancellationReason": null
}
```

### 3. Cancel Appointment with Reason (PATCH /api/appointments/{id}/cancel-with-reason)

**Query Parameter**: `reason=Patient requested cancellation due to emergency`

### 3. Reschedule Appointment (PUT /api/appointments/{id}/reschedule)

**Query Parameter**: `newDateTime=2024-12-26T10:00:00`

### 4. Sample Test Data

#### Valid Appointment Creation:
```json
{
  "patientId": "PAT001",
  "doctorId": "DOC001",
  "appointmentDateTime": "2024-12-30T09:00:00",
  "notes": "Initial consultation"
}
```

#### Another Valid Appointment:
```json
{
  "patientId": "PAT002",
  "doctorId": "DOC002",
  "appointmentDateTime": "2024-12-30T11:30:00",
  "notes": "Follow-up visit"
}
```

#### Emergency Appointment:
```json
{
  "patientId": "PAT003",
  "doctorId": "DOC001",
  "appointmentDateTime": "2024-12-31T15:00:00",
  "notes": "Emergency consultation"
}
```

## Testing Workflow in Swagger

### Step 1: Create Appointments
1. Use POST `/api/appointments` with the sample request bodies above
2. Note the returned appointment IDs for further operations

### Step 2: Retrieve Appointments
1. GET `/api/appointments` - Get all appointments
2. GET `/api/appointments/{id}` - Get specific appointment
3. GET `/api/appointments/patient/PAT001` - Get patient appointments
4. GET `/api/appointments/doctor/DOC001` - Get doctor appointments
5. GET `/api/appointments/status/SCHEDULED` - Get by status

### Step 3: Update Operations
1. PUT `/api/appointments/{id}` - Update appointment details
2. PUT `/api/appointments/{id}/reschedule` - Reschedule appointment
3. PATCH `/api/appointments/{id}/cancel` - Cancel appointment

### Step 4: Advanced Queries
1. GET `/api/appointments/patient/PAT001/upcoming?days=7` - Upcoming appointments

## Status Values

Valid appointment statuses:
- `SCHEDULED`
- `COMPLETED`
- `CANCELLED`
- `RESCHEDULED`

## Business Rules to Test

### Valid Scenarios:
- Appointments during clinic hours (8 AM - 6 PM)
- Weekday appointments only
- Future dates only
- 30-minute time slots

### Invalid Scenarios (will return errors):
- Past appointment dates
- Weekend appointments
- Outside clinic hours
- Conflicting time slots for same doctor
- More than 16 appointments per doctor per day

## Authentication Note

Swagger UI is configured to work without authentication for testing purposes. In production, you would need to configure proper authentication headers.
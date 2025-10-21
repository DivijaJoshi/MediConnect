package com.healthcare.appointment.controller;

import com.healthcare.appointment.model.Appointment;
import com.healthcare.appointment.model.Bill;
import com.healthcare.appointment.model.Reminder;
import com.healthcare.appointment.repository.BillRepository;
import com.healthcare.appointment.repository.ReminderRepository;
import com.healthcare.appointment.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
@Tag(name = "Appointment Management", description = "APIs for managing healthcare appointments")
public class AppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);
    private final AppointmentService appointmentService;
    
    @Autowired
    private BillRepository billRepository;
    
    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @Operation(summary = "Create a new appointment")
    public ResponseEntity<?> createAppointment(@Valid @RequestBody Appointment appointment) {
        try {
            Appointment createdAppointment = appointmentService.createAppointment(appointment);
            logger.info("Appointment created successfully");
            return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid appointment data provided");
            return new ResponseEntity<>(Map.of("error", "Invalid appointment data"), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            logger.error("Error creating appointment");
            return new ResponseEntity<>(Map.of("error", "Internal server error"), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    @Operation(summary = "Get all appointments")
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get appointment by ID")
    public ResponseEntity<?> getAppointmentById(@PathVariable String id) {
        try {
            Appointment appointment = appointmentService.getAppointmentById(id);
            return new ResponseEntity<>(appointment, HttpStatus.OK);
        } catch (RuntimeException e) {
            logger.warn("Appointment not found");
            return new ResponseEntity<>(Map.of("error", "Appointment not found"), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update appointment")
    public ResponseEntity<?> updateAppointment(@PathVariable String id, 
                                                       @Valid @RequestBody Appointment appointmentDetails) {
        try {
            Appointment updatedAppointment = appointmentService.updateAppointment(id, appointmentDetails);
            logger.info("Appointment updated successfully");
            return new ResponseEntity<>(updatedAppointment, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid appointment update data");
            return new ResponseEntity<>(Map.of("error", "Invalid appointment data"), HttpStatus.BAD_REQUEST);
        } catch (RuntimeException e) {
            logger.warn("Appointment not found for update");
            return new ResponseEntity<>(Map.of("error", "Appointment not found"), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete appointment")
    public ResponseEntity<?> deleteAppointment(@PathVariable String id) {
        try {
            appointmentService.deleteAppointment(id);
            logger.info("Appointment deleted successfully");
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (RuntimeException e) {
            logger.warn("Appointment not found for deletion");
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Appointment not found"));
        } catch (Exception e) {
            logger.error("Error deleting appointment");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Internal server error"));
        }
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get appointments by patient ID")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatientId(@PathVariable String patientId) {
        List<Appointment> appointments = appointmentService.getAppointmentsByPatientId(patientId);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "Get appointments by doctor ID")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctorId(@PathVariable String doctorId) {
        List<Appointment> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get appointments by status")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(@PathVariable String status) {
        List<Appointment> appointments = appointmentService.getAppointmentsByStatus(status);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "Cancel appointment")
    public ResponseEntity<?> cancelAppointment(@PathVariable String id) {
        try {
            Appointment cancelledAppointment = appointmentService.cancelAppointment(id);
            logger.info("Appointment cancelled successfully");
            return new ResponseEntity<>(cancelledAppointment, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid cancellation request");
            return new ResponseEntity<>(Map.of("error", "Cannot cancel appointment"), HttpStatus.BAD_REQUEST);
        } catch (RuntimeException e) {
            logger.warn("Appointment not found for cancellation");
            return new ResponseEntity<>(Map.of("error", "Appointment not found"), HttpStatus.NOT_FOUND);
        }
    }
    

}
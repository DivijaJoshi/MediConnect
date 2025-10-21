package com.healthcare.appointment.util;

import com.healthcare.appointment.model.Appointment;
import com.healthcare.appointment.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * Utility class for validating appointment business rules.
 * Contains reusable validation methods for healthcare appointments.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
@Component
public class AppointmentValidator {

    private final AppointmentRepository appointmentRepository;
    
    // Business constants
    private static final int MAX_APPOINTMENTS_PER_DAY = 16;
    private static final LocalTime CLINIC_START_TIME = LocalTime.of(8, 0);
    private static final LocalTime CLINIC_END_TIME = LocalTime.of(18, 0);

    /**
     * Constructor for dependency injection.
     * 
     * @param appointmentRepository the appointment repository
     */
    public AppointmentValidator(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    /**
     * Validates appointment creation business rules.
     * 
     * @param appointment the appointment to validate
     * @throws IllegalArgumentException if validation fails
     */
    public void validateAppointmentCreation(Appointment appointment) {
        validateAppointmentDateTime(appointment.getAppointmentDateTime());
        validatePatientId(appointment.getPatientId());
        validateDoctorId(appointment.getDoctorId());
        validateDailyAppointmentLimit(appointment.getDoctorId(), appointment.getAppointmentDateTime());
    }

    /**
     * Validates appointment date and time.
     * 
     * @param dateTime the appointment date and time
     * @throws IllegalArgumentException if validation fails
     */
    public void validateAppointmentDateTime(LocalDateTime dateTime) {
        if (dateTime.isBefore(LocalDateTime.now().minusDays(1))) {
            throw new IllegalArgumentException("Appointment cannot be scheduled in the past");
        }
        
        if (dateTime.isAfter(LocalDateTime.now().plusMonths(6))) {
            throw new IllegalArgumentException("Appointments cannot be scheduled more than 6 months in advance");
        }
    }

    /**
     * Validates patient ID.
     * 
     * @param patientId the patient ID
     * @throws IllegalArgumentException if validation fails
     */
    public void validatePatientId(String patientId) {
        if (patientId == null || patientId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient ID is required");
        }
    }

    /**
     * Validates doctor ID.
     * 
     * @param doctorId the doctor ID
     * @throws IllegalArgumentException if validation fails
     */
    public void validateDoctorId(String doctorId) {
        if (doctorId == null || doctorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor ID is required");
        }
    }

    /**
     * Validates daily appointment limit for a doctor.
     * 
     * @param doctorId the doctor ID
     * @param dateTime the appointment date and time
     * @throws IllegalArgumentException if limit exceeded
     */
    public void validateDailyAppointmentLimit(String doctorId, LocalDateTime dateTime) {
        LocalDateTime startOfDay = dateTime.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        
        List<Appointment> dailyAppointments = appointmentRepository
                .findByDoctorIdAndDate(doctorId, startOfDay, endOfDay);
        
        long scheduledCount = dailyAppointments.stream()
                .filter(apt -> "SCHEDULED".equals(apt.getStatus()) || "RESCHEDULED".equals(apt.getStatus()))
                .count();
        
        if (scheduledCount >= MAX_APPOINTMENTS_PER_DAY) {
            throw new IllegalArgumentException("Doctor has reached maximum appointments for the day");
        }
    }

    /**
     * Validates status transition rules.
     * 
     * @param currentStatus the current status
     * @param newStatus the new status
     * @throws IllegalArgumentException if transition is invalid
     */
    public void validateStatusTransition(String currentStatus, String newStatus) {
        if ("COMPLETED".equals(currentStatus) && !"COMPLETED".equals(newStatus)) {
            throw new IllegalArgumentException("Cannot change status of completed appointments");
        }
        
        if ("CANCELLED".equals(currentStatus) && !"CANCELLED".equals(newStatus)) {
            throw new IllegalArgumentException("Cannot change status of cancelled appointments");
        }
    }
}
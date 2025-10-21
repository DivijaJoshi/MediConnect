package com.healthcare.appointment.service;

import com.healthcare.appointment.model.Appointment;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service interface for managing healthcare appointments.
 * Defines business operations for appointment management.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
public interface AppointmentService {

    /**
     * Creates a new appointment with business validation.
     * 
     * @param appointment the appointment to create
     * @return the created appointment
     * @throws IllegalArgumentException if appointment data is invalid
     */
    Appointment createAppointment(Appointment appointment);

    /**
     * Retrieves all appointments from the system.
     * 
     * @return list of all appointments
     */
    List<Appointment> getAllAppointments();

    /**
     * Retrieves an appointment by its unique identifier.
     * 
     * @param id the appointment ID
     * @return the appointment if found
     * @throws RuntimeException if appointment not found
     */
    Appointment getAppointmentById(String id);

    /**
     * Updates an existing appointment with new details.
     * 
     * @param id the appointment ID
     * @param appointmentDetails the updated appointment details
     * @return the updated appointment
     * @throws RuntimeException if appointment not found
     */
    Appointment updateAppointment(String id, Appointment appointmentDetails);

    /**
     * Deletes an appointment from the system.
     * 
     * @param id the appointment ID
     * @throws RuntimeException if appointment not found
     */
    void deleteAppointment(String id);

    /**
     * Retrieves all appointments for a specific patient.
     * 
     * @param patientId the patient ID
     * @return list of patient appointments
     */
    List<Appointment> getAppointmentsByPatientId(String patientId);

    /**
     * Retrieves all appointments for a specific doctor.
     * 
     * @param doctorId the doctor ID
     * @return list of doctor appointments
     */
    List<Appointment> getAppointmentsByDoctorId(String doctorId);

    /**
     * Retrieves appointments by their current status.
     * 
     * @param status the appointment status
     * @return list of appointments with the specified status
     */
    List<Appointment> getAppointmentsByStatus(String status);

    /**
     * Cancels an appointment by changing its status.
     * 
     * @param id the appointment ID
     * @return the cancelled appointment
     * @throws RuntimeException if appointment not found
     */
    Appointment cancelAppointment(String id);

    /**
     * Cancels an appointment with a specific reason.
     * 
     * @param id the appointment ID
     * @param reason the cancellation reason
     * @return the cancelled appointment
     * @throws RuntimeException if appointment not found
     */
    Appointment cancelAppointmentWithReason(String id, String reason);

    /**
     * Reschedules an appointment to a new date and time.
     * 
     * @param id the appointment ID
     * @param newDateTime the new appointment date and time
     * @return the rescheduled appointment
     * @throws RuntimeException if appointment not found or invalid date
     */
    Appointment rescheduleAppointment(String id, LocalDateTime newDateTime);

    /**
     * Checks if a doctor is available at a specific time slot.
     * 
     * @param doctorId the doctor ID
     * @param dateTime the requested date and time
     * @return true if doctor is available, false otherwise
     */
    boolean isDoctorAvailable(String doctorId, LocalDateTime dateTime);

    /**
     * Gets upcoming appointments for a patient within specified days.
     * 
     * @param patientId the patient ID
     * @param days number of days to look ahead
     * @return list of upcoming appointments
     */
    List<Appointment> getUpcomingAppointments(String patientId, int days);
}
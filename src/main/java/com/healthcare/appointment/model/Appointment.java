package com.healthcare.appointment.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Appointment entity representing a healthcare appointment in the system.
 * This class maps to the "appointments" collection in MongoDB.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
@Document(collection = "appointments")
public class Appointment {

    /**
     * Unique identifier for the appointment
     */
    @Id
    private String id;

    /**
     * Patient identifier for the appointment
     */
    @NotBlank(message = "Patient ID is required")
    @Field("patient_id")
    private String patientId;

    /**
     * Doctor identifier for the appointment
     */
    @NotBlank(message = "Doctor ID is required")
    @Field("doctor_id")
    private String doctorId;

    /**
     * Date and time of the appointment
     */
    @NotNull(message = "Appointment date and time is required")
    @Field("appointment_datetime")
    private LocalDateTime appointmentDateTime;

    /**
     * Current status of the appointment
     */
    @NotBlank(message = "Status is required")
    private String status;

    /**
     * Additional notes for the appointment
     */
    private String notes;

    /**
     * Reason for appointment cancellation
     */
    @Field("cancellation_reason")
    private String cancellationReason;

    /**
     * Default constructor
     */
    public Appointment() {}

    /**
     * Constructor with all required fields
     * 
     * @param patientId the patient identifier
     * @param doctorId the doctor identifier
     * @param appointmentDateTime the appointment date and time
     * @param status the appointment status
     */
    public Appointment(String patientId, String doctorId, LocalDateTime appointmentDateTime, String status) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDateTime = appointmentDateTime;
        this.status = status;
    }

    // Getters and Setters

    /**
     * Gets the appointment ID
     * @return the appointment ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the appointment ID
     * @param id the appointment ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the patient ID
     * @return the patient ID
     */
    public String getPatientId() {
        return patientId;
    }

    /**
     * Sets the patient ID
     * @param patientId the patient ID
     */
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    /**
     * Gets the doctor ID
     * @return the doctor ID
     */
    public String getDoctorId() {
        return doctorId;
    }

    /**
     * Sets the doctor ID
     * @param doctorId the doctor ID
     */
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    /**
     * Gets the appointment date and time
     * @return the appointment date and time
     */
    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    /**
     * Sets the appointment date and time
     * @param appointmentDateTime the appointment date and time
     */
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    /**
     * Gets the appointment status
     * @return the appointment status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the appointment status
     * @param status the appointment status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the appointment notes
     * @return the appointment notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets the appointment notes
     * @param notes the appointment notes
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Gets the cancellation reason
     * @return the cancellation reason
     */
    public String getCancellationReason() {
        return cancellationReason;
    }

    /**
     * Sets the cancellation reason
     * @param cancellationReason the cancellation reason
     */
    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }
}
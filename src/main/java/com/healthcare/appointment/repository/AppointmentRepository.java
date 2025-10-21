package com.healthcare.appointment.repository;

import com.healthcare.appointment.model.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Appointment entity.
 * Provides CRUD operations and custom queries for appointment management.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
@Repository
public interface AppointmentRepository extends MongoRepository<Appointment, String> {

    /**
     * Finds all appointments for a specific patient.
     * 
     * @param patientId the patient identifier
     * @return list of appointments for the patient
     */
    List<Appointment> findByPatientId(String patientId);

    /**
     * Finds all appointments for a specific doctor.
     * 
     * @param doctorId the doctor identifier
     * @return list of appointments for the doctor
     */
    List<Appointment> findByDoctorId(String doctorId);

    /**
     * Finds appointments by status.
     * 
     * @param status the appointment status
     * @return list of appointments with the specified status
     */
    List<Appointment> findByStatus(String status);

    /**
     * Finds appointments within a date range.
     * 
     * @param startDate the start date and time
     * @param endDate the end date and time
     * @return list of appointments within the date range
     */
    List<Appointment> findByAppointmentDateTimeBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Finds appointments for a specific doctor on a specific date.
     * 
     * @param doctorId the doctor identifier
     * @param startDate the start of the day
     * @param endDate the end of the day
     * @return list of appointments for the doctor on the specified date
     */
    @Query("{'doctorId': ?0, 'appointmentDateTime': {$gte: ?1, $lt: ?2}}")
    List<Appointment> findByDoctorIdAndDate(String doctorId, LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Counts appointments for a specific patient.
     * 
     * @param patientId the patient identifier
     * @return number of appointments for the patient
     */
    long countByPatientId(String patientId);
}
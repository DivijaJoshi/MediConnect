package com.healthcare.appointment.service;

import com.healthcare.appointment.model.Appointment;
import com.healthcare.appointment.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AppointmentService class.
 * Tests business logic for appointment management.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    private Appointment testAppointment;

    /**
     * Sets up test data before each test method.
     */
    @BeforeEach
    void setUp() {
        testAppointment = new Appointment();
        testAppointment.setId("1");
        testAppointment.setPatientId("patient123");
        testAppointment.setDoctorId("doctor456");
        testAppointment.setAppointmentDateTime(LocalDateTime.now().plusDays(1));
        testAppointment.setStatus("SCHEDULED");
        testAppointment.setNotes("Regular checkup");
    }

    /**
     * Tests successful appointment creation.
     */
    @Test
    void testCreateAppointment_Success() {
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(testAppointment);

        Appointment result = appointmentService.createAppointment(testAppointment);

        assertNotNull(result);
        assertEquals("SCHEDULED", result.getStatus());
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }

    /**
     * Tests appointment retrieval by ID.
     */
    @Test
    void testGetAppointmentById_Success() {
        when(appointmentRepository.findById("1")).thenReturn(Optional.of(testAppointment));

        Appointment result = appointmentService.getAppointmentById("1");

        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(appointmentRepository, times(1)).findById("1");
    }

    /**
     * Tests appointment not found scenario.
     */
    @Test
    void testGetAppointmentById_NotFound() {
        when(appointmentRepository.findById("999")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> appointmentService.getAppointmentById("999"));
        verify(appointmentRepository, times(1)).findById("999");
    }
}
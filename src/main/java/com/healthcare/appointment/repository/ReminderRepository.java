package com.healthcare.appointment.repository;

import com.healthcare.appointment.model.Reminder;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends MongoRepository<Reminder, String> {
    List<Reminder> findByUserId(String userId);
    List<Reminder> findByPatientId(String patientId);
    List<Reminder> findByType(String type);
    List<Reminder> findByReminderDateTimeBetween(LocalDateTime start, LocalDateTime end);
}
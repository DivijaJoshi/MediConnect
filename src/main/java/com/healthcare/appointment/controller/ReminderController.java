package com.healthcare.appointment.controller;

import com.healthcare.appointment.model.Reminder;
import com.healthcare.appointment.repository.ReminderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@CrossOrigin(origins = "*")
public class ReminderController {

    @Autowired
    private ReminderRepository reminderRepository;

    @PostMapping
    public ResponseEntity<Reminder> createReminder(@RequestBody Reminder reminder) {
        reminder.setUserId("system");
        reminder.setCreatedDate(LocalDateTime.now());
        Reminder saved = reminderRepository.save(reminder);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Reminder>> getAllReminders() {
        return ResponseEntity.ok(reminderRepository.findAll());
    }
}
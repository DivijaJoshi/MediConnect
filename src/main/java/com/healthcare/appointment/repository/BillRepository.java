package com.healthcare.appointment.repository;

import com.healthcare.appointment.model.Bill;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillRepository extends MongoRepository<Bill, String> {
    List<Bill> findByPatientId(String patientId);
    List<Bill> findByStatus(String status);
    List<Bill> findByCreatedBy(String createdBy);
}
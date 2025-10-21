package com.healthcare.appointment.service.impl;

import com.healthcare.appointment.model.Bill;
import com.healthcare.appointment.repository.BillRepository;
import com.healthcare.appointment.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BillServiceImpl implements BillService {

    private final BillRepository billRepository;

    @Autowired
    public BillServiceImpl(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @Override
    public Bill createBill(Bill bill, String createdBy) {
        if (bill == null) {
            throw new IllegalArgumentException("Bill cannot be null");
        }
        if (bill.getPatientId() == null || bill.getPatientId().trim().isEmpty()) {
            throw new IllegalArgumentException("Patient ID is required");
        }
        if (bill.getAmount() == null || bill.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        
        bill.setCreatedBy(createdBy);
        bill.setCreatedDate(LocalDateTime.now());
        if (bill.getStatus() == null) {
            bill.setStatus("PENDING");
        }
        
        return billRepository.save(bill);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Bill> getAllBills(String username) {
        if ("admin".equals(username)) {
            return billRepository.findAll();
        } else {
            return billRepository.findByCreatedBy(username);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Bill getBillById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Bill ID cannot be null or empty");
        }
        return billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + id));
    }

    @Override
    public Bill updateBill(String id, Bill billDetails) {
        Bill existingBill = getBillById(id);
        
        if (billDetails.getPatientName() != null) {
            existingBill.setPatientName(billDetails.getPatientName());
        }
        if (billDetails.getPatientId() != null) {
            existingBill.setPatientId(billDetails.getPatientId());
        }
        if (billDetails.getAmount() != null && billDetails.getAmount() > 0) {
            existingBill.setAmount(billDetails.getAmount());
        }
        if (billDetails.getService() != null) {
            existingBill.setService(billDetails.getService());
        }
        if (billDetails.getStatus() != null) {
            existingBill.setStatus(billDetails.getStatus());
        }
        
        return billRepository.save(existingBill);
    }

    @Override
    public void deleteBill(String id) {
        Bill bill = getBillById(id);
        billRepository.delete(bill);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Bill> getBillsByPatientId(String patientId) {
        return billRepository.findByPatientId(patientId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Bill> getBillsByStatus(String status) {
        return billRepository.findByStatus(status);
    }
}
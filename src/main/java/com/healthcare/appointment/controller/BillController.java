package com.healthcare.appointment.controller;

import com.healthcare.appointment.model.Bill;
import com.healthcare.appointment.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {

    @Autowired
    private BillRepository billRepository;

    @PostMapping
    public ResponseEntity<Bill> createBill(@RequestBody Bill bill) {
        bill.setCreatedDate(LocalDateTime.now());
        bill.setCreatedBy("system");
        if (bill.getStatus() == null) {
            bill.setStatus("PENDING");
        }
        Bill saved = billRepository.save(bill);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Bill>> getAllBills() {
        return ResponseEntity.ok(billRepository.findAll());
    }
}
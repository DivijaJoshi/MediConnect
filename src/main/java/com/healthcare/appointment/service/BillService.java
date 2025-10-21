package com.healthcare.appointment.service;

import com.healthcare.appointment.model.Bill;
import java.util.List;

public interface BillService {
    Bill createBill(Bill bill, String createdBy);
    List<Bill> getAllBills(String username);
    Bill getBillById(String id);
    Bill updateBill(String id, Bill billDetails);
    void deleteBill(String id);
    List<Bill> getBillsByPatientId(String patientId);
    List<Bill> getBillsByStatus(String status);
}
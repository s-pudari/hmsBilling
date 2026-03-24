package com.hospital.billing.repository;

import com.hospital.billing.model.Payment;
import com.hospital.billing.model.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByInvoiceId(Long invoiceId);
    List<Payment> findByMethod(PaymentMethod method);
}
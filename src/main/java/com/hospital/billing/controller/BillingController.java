package com.hospital.billing.controller;

import com.hospital.billing.model.Invoice;
import com.hospital.billing.model.InvoiceStatus;
import com.hospital.billing.model.Payment;
import com.hospital.billing.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BillingController {

    @Autowired
    private BillingService billingService;

    // Invoice Endpoints
    @PostMapping("/invoices/generate")
    public ResponseEntity<Invoice> generateInvoice(
            @RequestParam Long appointmentId,
            @RequestBody Invoice invoiceDetails) {
        Invoice invoice = billingService.generateInvoice(appointmentId, invoiceDetails);
        return new ResponseEntity<>(invoice, HttpStatus.CREATED);
    }

    @GetMapping("/invoices")
    public ResponseEntity<List<Invoice>> getInvoices(
            @RequestParam(required = false) Long patientId,
            @RequestParam(required = false) InvoiceStatus status) {
        List<Invoice> invoices = billingService.getInvoices(patientId, status);
        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/invoices/{id}")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable Long id) {
        Invoice invoice = billingService.getInvoiceById(id);
        return ResponseEntity.ok(invoice);
    }

    @PutMapping("/invoices/{id}/cancel")
    public ResponseEntity<Invoice> cancelInvoice(@PathVariable Long id) {
        Invoice invoice = billingService.cancelInvoice(id);
        return ResponseEntity.ok(invoice);
    }

    // Payment Endpoints
    @PostMapping("/payments")
    public ResponseEntity<Payment> makePayment(@RequestBody Payment payment) {
        Payment savedPayment = billingService.makePayment(payment);
        return new ResponseEntity<>(savedPayment, HttpStatus.CREATED);
    }

    @GetMapping("/payments")
    public ResponseEntity<List<Payment>> getPayments(
            @RequestParam(required = false) Long invoiceId) {
        List<Payment> payments = billingService.getPayments(invoiceId);
        return ResponseEntity.ok(payments);
    }

    @GetMapping("/payments/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        Payment payment = billingService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }
}
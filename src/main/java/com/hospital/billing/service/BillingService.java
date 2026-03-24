package com.hospital.billing.service;

import com.hospital.billing.exception.BadRequestException;
import com.hospital.billing.exception.DuplicateResourceException;
import com.hospital.billing.exception.ResourceNotFoundException;
import com.hospital.billing.model.Invoice;
import com.hospital.billing.model.InvoiceStatus;
import com.hospital.billing.model.Payment;
import com.hospital.billing.model.Tariff;
import com.hospital.billing.repository.InvoiceRepository;
import com.hospital.billing.repository.PaymentRepository;
import com.hospital.billing.repository.TariffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BillingService {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.10");

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private TariffRepository tariffRepository;

    public Invoice generateInvoice(Long appointmentId, Invoice invoiceDetails) {
        // Validate required fields
        if (invoiceDetails.getPatientId() == null) {
            throw new BadRequestException("Patient ID is required");
        }

        // Check if invoice already exists for this appointment
        Optional<Invoice> existingInvoice = invoiceRepository.findByAppointmentId(appointmentId);
        if (existingInvoice.isPresent()) {
            throw new DuplicateResourceException("Invoice already exists for appointment: " + appointmentId);
        }

        invoiceDetails.setAppointmentId(appointmentId);
        invoiceDetails.setCreatedAt(LocalDateTime.now());
        invoiceDetails.setStatus(InvoiceStatus.DUE);

        // If amount is not set, try to get from tariff
        if (invoiceDetails.getAmount() == null) {
            invoiceDetails.setAmount(BigDecimal.ZERO);
        }

        // Calculate tax and total
        BigDecimal tax = invoiceDetails.getAmount().multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
        invoiceDetails.setTax(tax);
        invoiceDetails.setTotal(invoiceDetails.getAmount().add(tax));

        return invoiceRepository.save(invoiceDetails);
    }

    public Invoice getInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice", id));
    }

    public List<Invoice> getInvoices(Long patientId, InvoiceStatus status) {
        if (patientId != null && status != null) {
            return invoiceRepository.findByPatientIdAndStatus(patientId, status);
        } else if (patientId != null) {
            return invoiceRepository.findByPatientId(patientId);
        } else if (status != null) {
            return invoiceRepository.findByStatus(status);
        }
        return invoiceRepository.findAll();
    }

    public Invoice cancelInvoice(Long invoiceId) {
        Invoice invoice = getInvoiceById(invoiceId);
        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new BadRequestException("Cannot cancel a paid invoice");
        }
        invoice.setStatus(InvoiceStatus.CANCELLED);
        return invoiceRepository.save(invoice);
    }

    public Payment makePayment(Payment payment) {
        // Validate invoice exists
        Invoice invoice = getInvoiceById(payment.getInvoiceId());
        
        if (invoice.getStatus() == InvoiceStatus.PAID) {
            throw new BadRequestException("Invoice is already paid");
        }
        if (invoice.getStatus() == InvoiceStatus.CANCELLED) {
            throw new BadRequestException("Cannot pay a cancelled invoice");
        }

        // Set payment amount to invoice total if not specified
        if (payment.getAmount() == null) {
            payment.setAmount(invoice.getTotal());
        }

        payment.setPaidAt(LocalDateTime.now());
        Payment savedPayment = paymentRepository.save(payment);

        // Update invoice status to PAID
        invoice.setStatus(InvoiceStatus.PAID);
        invoiceRepository.save(invoice);

        return savedPayment;
    }

    public List<Payment> getPayments(Long invoiceId) {
        if (invoiceId != null) {
            return paymentRepository.findByInvoiceId(invoiceId);
        }
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", id));
    }
}
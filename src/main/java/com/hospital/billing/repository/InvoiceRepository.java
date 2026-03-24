package com.hospital.billing.repository;

import com.hospital.billing.model.Invoice;
import com.hospital.billing.model.InvoiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByPatientId(Long patientId);
    List<Invoice> findByStatus(InvoiceStatus status);
    List<Invoice> findByPatientIdAndStatus(Long patientId, InvoiceStatus status);
    Optional<Invoice> findByAppointmentId(Long appointmentId);
    List<Invoice> findByDoctorId(Long doctorId);
}
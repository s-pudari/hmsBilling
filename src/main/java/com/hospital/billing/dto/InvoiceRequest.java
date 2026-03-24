package com.hospital.billing.dto;

import java.math.BigDecimal;

public class InvoiceRequest {
    private Long patientId;
    private Long doctorId;
    private BigDecimal amount;

    public InvoiceRequest() {}

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}

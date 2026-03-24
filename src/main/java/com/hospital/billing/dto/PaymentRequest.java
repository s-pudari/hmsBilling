package com.hospital.billing.dto;

import com.hospital.billing.model.PaymentMethod;
import java.math.BigDecimal;

public class PaymentRequest {
    private Long invoiceId;
    private PaymentMethod method;
    private BigDecimal amount;
    private String referenceNo;

    public PaymentRequest() {}

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getReferenceNo() { return referenceNo; }
    public void setReferenceNo(String referenceNo) { this.referenceNo = referenceNo; }
}

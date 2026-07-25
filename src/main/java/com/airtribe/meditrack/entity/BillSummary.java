package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.enums.BillingType;
import com.airtribe.meditrack.util.DateUtil;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Immutable BillSummary Class.
 * Demonstrates immutability pattern in Java:
 * 1. Class is declared final (cannot be extended).
 * 2. All fields are private and final.
 * 3. No setter methods are provided.
 * 4. Defensive copying is used for mutable objects like LocalDateTime.
 * 5. Completely thread-safe.
 */
public final class BillSummary implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String billId;
    private final String patientName;
    private final String doctorName;
    private final double totalAmount;
    private final LocalDateTime paymentDate;
    private final BillingType billingType;

    public BillSummary(String billId, String patientName, String doctorName,
                       double totalAmount, LocalDateTime paymentDate, BillingType billingType) {
        this.billId = billId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.totalAmount = totalAmount;
        // Defensive copy of mutable LocalDateTime object
        this.paymentDate = paymentDate != null ? LocalDateTime.from(paymentDate) : LocalDateTime.now();
        this.billingType = billingType != null ? billingType : BillingType.STANDARD;
    }

    public String getBillId() {
        return billId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Returns defensive copy of paymentDate to maintain immutability.
     */
    public LocalDateTime getPaymentDate() {
        return paymentDate != null ? LocalDateTime.from(paymentDate) : null;
    }

    public BillingType getBillingType() {
        return billingType;
    }

    public String getFormattedPaymentDate() {
        return DateUtil.formatDisplayDateTime(paymentDate);
    }

    @Override
    public String toString() {
        return String.format("BillSummary[ID=%s, Patient='%s', Doctor='%s', Total=$%.2f, Date=%s, Type=%s]",
                billId, patientName, doctorName, totalAmount, getFormattedPaymentDate(), billingType);
    }
}

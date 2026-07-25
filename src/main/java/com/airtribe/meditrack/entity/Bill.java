package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.enums.BillingType;
import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;
import java.time.LocalDateTime;

/**
 * Represents a Billing record for an appointment.
 * Implements Payable interface.
 */
public class Bill extends MedicalEntity implements Payable {
    private static final long serialVersionUID = 1L;

    private String billId;
    private String appointmentId;
    private double baseConsultationFee;
    private double additionalCharges;
    private double taxRate;
    private double discount;
    private BillingType billingType;
    private boolean isPaid;
    private LocalDateTime paymentDate;
    private String paymentMethod;

    public Bill() {
        super();
        this.baseConsultationFee = 0.0;
        this.additionalCharges = 0.0;
        this.taxRate = Constants.TAX_RATE;
        this.discount = 0.0;
        this.billingType = BillingType.STANDARD;
        this.isPaid = false;
    }

    public Bill(String billId, String appointmentId, double baseConsultationFee, double additionalCharges, BillingType billingType) {
        super(billId);
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.baseConsultationFee = baseConsultationFee;
        this.additionalCharges = additionalCharges;
        this.taxRate = Constants.TAX_RATE;
        this.billingType = billingType != null ? billingType : BillingType.STANDARD;
        this.discount = calculateDiscount(baseConsultationFee + additionalCharges, this.billingType);
        this.isPaid = false;
    }

    private double calculateDiscount(double subtotal, BillingType type) {
        if (type == BillingType.INSURANCE) {
            return subtotal * Constants.INSURANCE_DISCOUNT_PERCENT;
        } else if (type == BillingType.SENIOR_CITIZEN) {
            return subtotal * Constants.SENIOR_DISCOUNT_PERCENT;
        }
        return 0.0;
    }

    public String getBillId() {
        return getId();
    }

    public void setBillId(String billId) {
        setId(billId);
        this.billId = billId;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
        touch();
    }

    public double getBaseConsultationFee() {
        return baseConsultationFee;
    }

    public void setBaseConsultationFee(double baseConsultationFee) {
        Validator.validateNonNegativeNumber(baseConsultationFee, "Base Consultation Fee");
        this.baseConsultationFee = baseConsultationFee;
        recalculateDiscount();
        touch();
    }

    public double getAdditionalCharges() {
        return additionalCharges;
    }

    public void setAdditionalCharges(double additionalCharges) {
        Validator.validateNonNegativeNumber(additionalCharges, "Additional Charges");
        this.additionalCharges = additionalCharges;
        recalculateDiscount();
        touch();
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        Validator.validateNonNegativeNumber(taxRate, "Tax Rate");
        this.taxRate = taxRate;
        touch();
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        Validator.validateNonNegativeNumber(discount, "Discount");
        this.discount = discount;
        touch();
    }

    public BillingType getBillingType() {
        return billingType;
    }

    public void setBillingType(BillingType billingType) {
        Validator.validateNotNull(billingType, "Billing Type");
        this.billingType = billingType;
        recalculateDiscount();
        touch();
    }

    private void recalculateDiscount() {
        double subtotal = baseConsultationFee + additionalCharges;
        this.discount = calculateDiscount(subtotal, this.billingType);
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
        if (paid && paymentDate == null) {
            paymentDate = LocalDateTime.now();
        }
        touch();
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
        touch();
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    // --- Payable Interface Implementations ---

    @Override
    public double calculateTotalAmount() {
        double subtotal = (baseConsultationFee + additionalCharges) - discount;
        if (subtotal < 0) subtotal = 0;
        double taxAmount = subtotal * taxRate;
        return subtotal + taxAmount;
    }

    @Override
    public void processPayment(String paymentMethod) {
        Validator.validateStringNotEmpty(paymentMethod, "Payment Method");
        this.paymentMethod = paymentMethod;
        this.isPaid = true;
        this.paymentDate = LocalDateTime.now();
        touch();
    }

    @Override
    public String getPaymentDetails() {
        return String.format("Bill ID: %s | Appt ID: %s | Base: $%.2f | Extra: $%.2f | Discount: -$%.2f | Tax (18%%): $%.2f | Total: $%.2f | Type: %s | Status: %s",
                getId(), appointmentId, baseConsultationFee, additionalCharges, discount,
                ((baseConsultationFee + additionalCharges - discount) * taxRate),
                calculateTotalAmount(), billingType, isPaid ? "PAID (" + paymentMethod + " at " + DateUtil.formatDisplayDateTime(paymentDate) + ")" : "UNPAID");
    }

    // --- MedicalEntity Implementations ---

    @Override
    public String getSummary() {
        return String.format("Bill [%s] for Appt [%s]: Total $%.2f (%s)",
                getId(), appointmentId, calculateTotalAmount(), isPaid ? "PAID" : "UNPAID");
    }

    @Override
    public void validate() {
        Validator.validateStringNotEmpty(getId(), "Bill ID");
        Validator.validateNonNegativeNumber(baseConsultationFee, "Base Fee");
        Validator.validateNonNegativeNumber(additionalCharges, "Additional Charges");
    }

    /**
     * Helper to create an immutable BillSummary snapshot from this Bill.
     */
    public BillSummary toSummary(String patientName, String doctorName) {
        return new BillSummary(getId(), patientName, doctorName, calculateTotalAmount(), isPaid ? paymentDate : LocalDateTime.now(), billingType);
    }
}

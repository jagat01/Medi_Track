package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.enums.BillingType;
import com.airtribe.meditrack.util.IdGenerator;

/**
 * Factory Pattern implementation for generating Bill instances and resolving BillingStrategy.
 */
public class BillFactory {

    /**
     * Resolves the appropriate BillingStrategy algorithm object for a given BillingType.
     */
    public static BillingStrategy getStrategy(BillingType billingType) {
        if (billingType == null) {
            return new StandardBillingStrategy();
        }
        switch (billingType) {
            case INSURANCE:
                return new InsuranceBillingStrategy();
            case SENIOR_CITIZEN:
                return new SeniorDiscountBillingStrategy();
            case STANDARD:
            default:
                return new StandardBillingStrategy();
        }
    }

    /**
     * Factory method to create a new Bill with generated ID and assigned strategy type.
     */
    public static Bill createBill(String appointmentId, double baseConsultationFee, double additionalCharges, BillingType billingType) {
        String billId = IdGenerator.getInstance().generateBillId();
        return new Bill(billId, appointmentId, baseConsultationFee, additionalCharges, billingType);
    }
}

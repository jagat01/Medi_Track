package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.constants.Constants;

/**
 * Insurance Billing Strategy - 30% discount applied before tax.
 */
public class InsuranceBillingStrategy implements BillingStrategy {

    @Override
    public double calculateTotal(double baseFee, double additionalCharges, double taxRate) {
        double subtotal = baseFee + additionalCharges;
        double discount = subtotal * Constants.INSURANCE_DISCOUNT_PERCENT;
        double discountedSubtotal = subtotal - discount;
        return discountedSubtotal + (discountedSubtotal * taxRate);
    }

    @Override
    public String getStrategyName() {
        return "Insurance Coverage (30% Discount)";
    }
}

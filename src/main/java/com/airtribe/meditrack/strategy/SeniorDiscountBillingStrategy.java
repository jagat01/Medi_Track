package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.constants.Constants;

/**
 * Senior Citizen Billing Strategy - 20% discount applied before tax.
 */
public class SeniorDiscountBillingStrategy implements BillingStrategy {

    @Override
    public double calculateTotal(double baseFee, double additionalCharges, double taxRate) {
        double subtotal = baseFee + additionalCharges;
        double discount = subtotal * Constants.SENIOR_DISCOUNT_PERCENT;
        double discountedSubtotal = subtotal - discount;
        return discountedSubtotal + (discountedSubtotal * taxRate);
    }

    @Override
    public String getStrategyName() {
        return "Senior Citizen Discount (20% Discount)";
    }
}

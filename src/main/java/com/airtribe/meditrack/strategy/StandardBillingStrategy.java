package com.airtribe.meditrack.strategy;

/**
 * Standard Billing Strategy - Full price + tax, no discount.
 */
public class StandardBillingStrategy implements BillingStrategy {

    @Override
    public double calculateTotal(double baseFee, double additionalCharges, double taxRate) {
        double subtotal = baseFee + additionalCharges;
        return subtotal + (subtotal * taxRate);
    }

    @Override
    public String getStrategyName() {
        return "Standard Rate (0% Discount)";
    }
}

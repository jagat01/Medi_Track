package com.airtribe.meditrack.strategy;

/**
 * Strategy Pattern Interface for flexible billing calculation algorithms.
 */
public interface BillingStrategy {

    /**
     * Calculates the final bill total including discounts and taxes.
     *
     * @param baseFee base consultation fee
     * @param additionalCharges extra test or procedure charges
     * @param taxRate tax percentage (e.g. 0.18 for 18%)
     * @return final calculated total bill amount
     */
    double calculateTotal(double baseFee, double additionalCharges, double taxRate);

    /**
     * Returns description of discount/strategy applied.
     */
    String getStrategyName();
}

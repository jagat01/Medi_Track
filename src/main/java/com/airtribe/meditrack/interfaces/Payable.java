package com.airtribe.meditrack.interfaces;

/**
 * Interface representing payable entities.
 * Demonstrates interface contract, abstract methods, and default methods.
 */
public interface Payable {

    /**
     * Calculates the total payable amount.
     * @return total amount
     */
    double calculateTotalAmount();

    /**
     * Processes payment via given payment mode.
     * @param paymentMethod cash, credit, insurance, etc.
     */
    void processPayment(String paymentMethod);

    /**
     * Retrieves payment summary details.
     * @return string representation of payment details
     */
    String getPaymentDetails();

    /**
     * Default method demonstrating Java 8 interface default methods.
     * Formats receipt output for display.
     */
    default String printReceipt() {
        return "=== OFFICIAL RECEIPT ===\n" +
               getPaymentDetails() + "\n" +
               "Total Paid: $" + String.format("%.2f", calculateTotalAmount()) + "\n" +
               "========================";
    }
}

package com.airtribe.meditrack.enums;

/**
 * Enum representing supported billing strategies/types.
 */
public enum BillingType {
    STANDARD("Standard Cash/Card Payment"),
    INSURANCE("Insurance Coverage (30% Discount)"),
    SENIOR_CITIZEN("Senior Citizen Benefit (20% Discount)");

    private final String description;

    BillingType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static BillingType fromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            return STANDARD;
        }
        for (BillingType type : BillingType.values()) {
            if (type.name().equalsIgnoreCase(text) || type.description.equalsIgnoreCase(text)) {
                return type;
            }
        }
        return STANDARD;
    }
}

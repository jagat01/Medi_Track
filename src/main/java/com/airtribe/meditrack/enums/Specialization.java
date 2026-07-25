package com.airtribe.meditrack.enums;

/**
 * Specialization Enum representing medical domains for doctors.
 * Demonstrates enum fields, constructors, getters, and custom logic.
 */
public enum Specialization {
    CARDIOLOGY("Cardiology", 1.5, "Heart and cardiovascular system care"),
    DERMATOLOGY("Dermatology", 1.2, "Skin, hair, and nail disorder treatment"),
    PEDIATRICS("Pediatrics", 1.1, "Infant, child, and adolescent medical care"),
    NEUROLOGY("Neurology", 1.6, "Nervous system and brain care"),
    GENERAL_PHYSICIAN("General Physician", 1.0, "General primary healthcare and diagnostics"),
    ORTHOPEDICS("Orthopedics", 1.4, "Bones, joints, ligaments, and muscle care"),
    GYNECOLOGY("Gynecology", 1.3, "Women's reproductive health care"),
    OPHTHALMOLOGY("Ophthalmology", 1.2, "Eye and vision care"),
    PSYCHIATRY("Psychiatry", 1.3, "Mental health and behavioral diagnostics");

    private final String displayName;
    private final double feeMultiplier;
    private final String description;

    Specialization(String displayName, double feeMultiplier, String description) {
        this.displayName = displayName;
        this.feeMultiplier = feeMultiplier;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getFeeMultiplier() {
        return feeMultiplier;
    }

    public String getDescription() {
        return description;
    }

    public static Specialization fromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            return GENERAL_PHYSICIAN;
        }
        for (Specialization s : Specialization.values()) {
            if (s.name().equalsIgnoreCase(text) || s.displayName.equalsIgnoreCase(text)) {
                return s;
            }
        }
        return GENERAL_PHYSICIAN;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

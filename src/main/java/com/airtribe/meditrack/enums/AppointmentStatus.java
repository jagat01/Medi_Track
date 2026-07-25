package com.airtribe.meditrack.enums;

/**
 * Represents the lifecycle status of an appointment.
 */
public enum AppointmentStatus {
    PENDING("Pending Confirmation"),
    CONFIRMED("Confirmed"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled");

    private final String displayStatus;

    AppointmentStatus(String displayStatus) {
        this.displayStatus = displayStatus;
    }

    public String getDisplayStatus() {
        return displayStatus;
    }

    public boolean isTerminal() {
        return this == COMPLETED || this == CANCELLED;
    }

    public boolean canBeCancelled() {
        return this == PENDING || this == CONFIRMED;
    }

    public static AppointmentStatus fromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            return PENDING;
        }
        for (AppointmentStatus status : AppointmentStatus.values()) {
            if (status.name().equalsIgnoreCase(text) || status.displayStatus.equalsIgnoreCase(text)) {
                return status;
            }
        }
        return PENDING;
    }

    @Override
    public String toString() {
        return displayStatus;
    }
}

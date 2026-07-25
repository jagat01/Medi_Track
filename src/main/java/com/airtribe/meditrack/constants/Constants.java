package com.airtribe.meditrack.constants;

import java.io.File;

/**
 * Global Constants for MediTrack Application.
 * Demonstrates static fields, final constants, and static initialization blocks.
 */
public final class Constants {

    // Private constructor to prevent instantiation
    private Constants() {
        throw new UnsupportedOperationException("Constants class cannot be instantiated.");
    }

    public static final String APP_NAME = "MediTrack Clinic & Appointment Management System";
    public static final String APP_VERSION = "1.0.0";
    public static final String DEVELOPER_ORG = "AirTribe";

    // Billing Constants
    public static final double TAX_RATE = 0.18; // 18% GST/Tax Rate
    public static final double INSURANCE_DISCOUNT_PERCENT = 0.30; // 30% discount
    public static final double SENIOR_DISCOUNT_PERCENT = 0.20; // 20% discount

    // File Storage Paths
    public static final String DATA_DIR = "data";
    public static final String PATIENTS_CSV = DATA_DIR + File.separator + "patients.csv";
    public static final String DOCTORS_CSV = DATA_DIR + File.separator + "doctors.csv";
    public static final String APPOINTMENTS_CSV = DATA_DIR + File.separator + "appointments.csv";
    public static final String DATA_SER = DATA_DIR + File.separator + "meditrack_state.ser";

    // Static Initialization Block demonstrating static setup
    static {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (created) {
                System.out.println("[CONFIG] Created data directory: " + dir.getAbsolutePath());
            }
        }
    }
}

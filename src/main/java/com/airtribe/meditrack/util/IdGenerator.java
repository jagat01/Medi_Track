package com.airtribe.meditrack.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Singleton Pattern Class for thread-safe ID Generation.
 * Demonstrates:
 * 1. Lazy Initialization with Double-Checked Locking (Thread-Safe Singleton).
 * 2. AtomicInteger for lock-free thread-safe ID sequence incrementing.
 */
public class IdGenerator implements Serializable {
    private static final long serialVersionUID = 1L;

    // Volatile instance for Double-Checked Locking
    private static volatile IdGenerator instance;

    // Eager static instance demonstration
    private static final IdGenerator EAGER_INSTANCE = new IdGenerator();

    private final AtomicInteger doctorCounter;
    private final AtomicInteger patientCounter;
    private final AtomicInteger appointmentCounter;
    private final AtomicInteger billCounter;

    // Private constructor to prevent external instantiation
    private IdGenerator() {
        this.doctorCounter = new AtomicInteger(100);
        this.patientCounter = new AtomicInteger(100);
        this.appointmentCounter = new AtomicInteger(1000);
        this.billCounter = new AtomicInteger(5000);
    }

    /**
     * Lazy Double-Checked Locking Singleton Accessor.
     */
    public static IdGenerator getInstance() {
        if (instance == null) {
            synchronized (IdGenerator.class) {
                if (instance == null) {
                    instance = new IdGenerator();
                }
            }
        }
        return instance;
    }

    /**
     * Eager Singleton Accessor demonstration.
     */
    public static IdGenerator getEagerInstance() {
        return EAGER_INSTANCE;
    }

    public String generateDoctorId() {
        return "DOC-" + doctorCounter.incrementAndGet();
    }

    public String generatePatientId() {
        return "PAT-" + patientCounter.incrementAndGet();
    }

    public String generateAppointmentId() {
        return "APT-" + appointmentCounter.incrementAndGet();
    }

    public String generateBillId() {
        return "BIL-" + billCounter.incrementAndGet();
    }

    // Reset or initialize counters if loading state
    public void setCounters(int doc, int pat, int apt, int bil) {
        doctorCounter.set(doc);
        patientCounter.set(pat);
        appointmentCounter.set(apt);
        billCounter.set(bil);
    }
}

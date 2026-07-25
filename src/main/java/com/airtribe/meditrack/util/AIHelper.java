package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.enums.Specialization;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * AI Recommendation & Slot Suggestion Helper (Rule-Based Expert Engine).
 * Demonstrates intelligent symptom mapping, specialization resolution, stream ranking,
 * and automated appointment slot suggestions.
 */
public final class AIHelper {

    private static final Map<String, Specialization> SYMPTOM_MAP = new HashMap<>();

    static {
        // Cardiology
        SYMPTOM_MAP.put("chest pain", Specialization.CARDIOLOGY);
        SYMPTOM_MAP.put("heart palpitations", Specialization.CARDIOLOGY);
        SYMPTOM_MAP.put("shortness of breath", Specialization.CARDIOLOGY);
        SYMPTOM_MAP.put("high blood pressure", Specialization.CARDIOLOGY);

        // Dermatology
        SYMPTOM_MAP.put("skin rash", Specialization.DERMATOLOGY);
        SYMPTOM_MAP.put("acne", Specialization.DERMATOLOGY);
        SYMPTOM_MAP.put("eczema", Specialization.DERMATOLOGY);
        SYMPTOM_MAP.put("hair loss", Specialization.DERMATOLOGY);

        // Pediatrics
        SYMPTOM_MAP.put("child fever", Specialization.PEDIATRICS);
        SYMPTOM_MAP.put("pediatric flu", Specialization.PEDIATRICS);
        SYMPTOM_MAP.put("growth issues", Specialization.PEDIATRICS);

        // Neurology
        SYMPTOM_MAP.put("severe headache", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("migraine", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("dizziness", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("seizures", Specialization.NEUROLOGY);
        SYMPTOM_MAP.put("numbness", Specialization.NEUROLOGY);

        // Orthopedics
        SYMPTOM_MAP.put("joint pain", Specialization.ORTHOPEDICS);
        SYMPTOM_MAP.put("fracture", Specialization.ORTHOPEDICS);
        SYMPTOM_MAP.put("back pain", Specialization.ORTHOPEDICS);
        SYMPTOM_MAP.put("knee injury", Specialization.ORTHOPEDICS);

        // Ophthalmology
        SYMPTOM_MAP.put("blurred vision", Specialization.OPHTHALMOLOGY);
        SYMPTOM_MAP.put("eye redness", Specialization.OPHTHALMOLOGY);

        // Psychiatry
        SYMPTOM_MAP.put("anxiety", Specialization.PSYCHIATRY);
        SYMPTOM_MAP.put("depression", Specialization.PSYCHIATRY);
        SYMPTOM_MAP.put("insomnia", Specialization.PSYCHIATRY);
    }

    private AIHelper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated.");
    }

    /**
     * Analyzes symptom text and recommends the most appropriate Specialization.
     */
    public static Specialization analyzeSymptoms(String symptomText) {
        if (symptomText == null || symptomText.trim().isEmpty()) {
            return Specialization.GENERAL_PHYSICIAN;
        }

        String lowerText = symptomText.toLowerCase();

        for (Map.Entry<String, Specialization> entry : SYMPTOM_MAP.entrySet()) {
            if (lowerText.contains(entry.getKey())) {
                return entry.getValue();
            }
        }

        return Specialization.GENERAL_PHYSICIAN;
    }

    /**
     * Finds and ranks the best doctors for a given symptom text using Java 8 Streams.
     */
    public static List<Doctor> recommendDoctorsForSymptoms(List<Doctor> doctors, String symptomText) {
        Specialization targetSpec = analyzeSymptoms(symptomText);

        return doctors.stream()
                .filter(Doctor::isAvailable)
                .sorted((d1, d2) -> {
                    // Match specialization first
                    boolean d1Match = d1.getSpecialization() == targetSpec;
                    boolean d2Match = d2.getSpecialization() == targetSpec;
                    if (d1Match && !d2Match) return -1;
                    if (!d1Match && d2Match) return 1;
                    // Secondary sort: experience years descending
                    return Integer.compare(d2.getExperienceYears(), d1.getExperienceYears());
                })
                .collect(Collectors.toList());
    }

    /**
     * Auto-suggests the next 3 available appointment time slots starting from tomorrow.
     */
    public static List<LocalDateTime> suggestAppointmentSlots() {
        List<LocalDateTime> slots = new ArrayList<>();
        LocalDateTime base = LocalDateTime.now().plusDays(1).withHour(9).withMinute(0).withSecond(0).withNano(0);

        slots.add(base);                          // 09:00 AM tomorrow
        slots.add(base.plusHours(2).plusMinutes(30)); // 11:30 AM tomorrow
        slots.add(base.plusHours(5));             // 02:00 PM tomorrow
        return slots;
    }
}

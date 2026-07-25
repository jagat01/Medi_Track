package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.PatientNotFoundException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service managing Patient operations.
 * Demonstrates Polymorphic Method Overloading (searchPatient by ID, name, age range)
 * and Deep Copying patient records.
 */
public class PatientService {

    private final DataStore<Patient> patientStore;

    public PatientService(DataStore<Patient> patientStore) {
        this.patientStore = patientStore;
    }

    public Patient registerPatient(String name, int age, String gender, String contactNumber,
                                   String email, String bloodGroup, boolean isEmergency) {
        String id = IdGenerator.getInstance().generatePatientId();
        Patient patient = new Patient(id, name, age, gender, contactNumber, email, bloodGroup, isEmergency);
        patient.validate();
        patientStore.save(patient);
        System.out.println(" [PATIENT REGISTERED] " + patient.getSummary());
        return patient;
    }

    public Patient getPatientById(String patientId) {
        return patientStore.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));
    }

    public List<Patient> getAllPatients() {
        return patientStore.findAll();
    }

    // --- POLYMORPHIC METHOD OVERLOADING ---

    /**
     * Overloaded Search #1: Search by Patient ID
     */
    public Patient searchPatient(String patientId) {
        return getPatientById(patientId);
    }

    /**
     * Overloaded Search #2: Search by Patient Name (partial or exact)
     */
    public List<Patient> searchPatient(String name, boolean exactMatch) {
        if (name == null || name.trim().isEmpty()) return getAllPatients();
        String target = name.toLowerCase().trim();
        return patientStore.findAll().stream()
                .filter(p -> exactMatch ? p.getName().equalsIgnoreCase(target) : p.getName().toLowerCase().contains(target))
                .collect(Collectors.toList());
    }

    /**
     * Overloaded Search #3: Search by Age Range
     */
    public List<Patient> searchPatient(int minAge, int maxAge) {
        return patientStore.findAll().stream()
                .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    /**
     * Creates a Deep Copy clone of a Patient entity.
     * Demonstrates deep copy semantics.
     */
    public Patient clonePatientRecord(String patientId) {
        Patient original = getPatientById(patientId);
        Patient cloned = original.clone();
        System.out.println(" [DEEP COPY CREATED] Cloned Patient ID: " + cloned.getPatientId() + " (Medical History reference is independent)");
        return cloned;
    }
}

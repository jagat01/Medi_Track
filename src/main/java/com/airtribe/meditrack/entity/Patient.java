package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.Validator;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a Patient in MediTrack.
 * Inherits from Person and implements Cloneable for Deep Copy demonstration.
 */
public class Patient extends Person implements Cloneable {
    private static final long serialVersionUID = 1L;

    private List<String> medicalHistory;
    private String bloodGroup;
    private boolean isEmergency;

    public Patient() {
        super();
        this.medicalHistory = new ArrayList<>();
        this.bloodGroup = "O+";
        this.isEmergency = false;
    }

    public Patient(String patientId, String name, int age, String gender, String contactNumber,
                   String email, String bloodGroup, boolean isEmergency) {
        super(patientId, name, age, gender, contactNumber, email);
        this.medicalHistory = new ArrayList<>();
        this.bloodGroup = bloodGroup != null ? bloodGroup : "O+";
        this.isEmergency = isEmergency;
    }

    public String getPatientId() {
        return getId();
    }

    public void setPatientId(String patientId) {
        setId(patientId);
    }

    public List<String> getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(List<String> medicalHistory) {
        this.medicalHistory = medicalHistory != null ? medicalHistory : new ArrayList<>();
        touch();
    }

    public void addMedicalRecord(String record) {
        if (record != null && !record.trim().isEmpty()) {
            this.medicalHistory.add(record.trim());
            touch();
        }
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        Validator.validateStringNotEmpty(bloodGroup, "Blood Group");
        this.bloodGroup = bloodGroup;
        touch();
    }

    public boolean isEmergency() {
        return isEmergency;
    }

    public void setEmergency(boolean emergency) {
        isEmergency = emergency;
        touch();
    }

    @Override
    public String getSummary() {
        return String.format("Patient %s [%s] | Age: %d | Blood Group: %s | Emergency: %s | History Records: %d",
                getName(), getId(), getAge(), bloodGroup, isEmergency ? "YES" : "No", medicalHistory.size());
    }

    @Override
    public void validate() {
        super.validate();
        Validator.validateStringNotEmpty(bloodGroup, "Blood Group");
    }

    /**
     * Deep Copy implementation for Patient.
     * Clones primitive/immutable fields and creates a independent deep copy of medicalHistory list.
     */
    @Override
    public Patient clone() {
        try {
            Patient cloned = (Patient) super.clone();
            // Deep copy of medicalHistory list to ensure reference independence
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning failed for Patient: " + e.getMessage());
        }
    }

    @Override
    public boolean matches(String keyword) {
        if (super.matches(keyword)) return true;
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String lower = keyword.toLowerCase().trim();
        return bloodGroup.toLowerCase().contains(lower) ||
               medicalHistory.stream().anyMatch(record -> record.toLowerCase().contains(lower));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(getId(), patient.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return getSummary();
    }
}

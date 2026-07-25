package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.util.Validator;
import java.util.Objects;

/**
 * Represents a Doctor in MediTrack.
 * Inherits from Person.
 */
public class Doctor extends Person {
    private static final long serialVersionUID = 1L;

    private Specialization specialization;
    private double consultationFee;
    private int experienceYears;
    private boolean isAvailable;

    public Doctor() {
        super();
        this.specialization = Specialization.GENERAL_PHYSICIAN;
        this.consultationFee = 500.0;
        this.experienceYears = 1;
        this.isAvailable = true;
    }

    public Doctor(String doctorId, String name, int age, String gender, String contactNumber,
                  String email, Specialization specialization, double consultationFee, int experienceYears) {
        super(doctorId, name, age, gender, contactNumber, email);
        this.specialization = specialization != null ? specialization : Specialization.GENERAL_PHYSICIAN;
        this.consultationFee = consultationFee;
        this.experienceYears = experienceYears;
        this.isAvailable = true;
    }

    public String getDoctorId() {
        return getId();
    }

    public void setDoctorId(String doctorId) {
        setId(doctorId);
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        Validator.validateNotNull(specialization, "Specialization");
        this.specialization = specialization;
        touch();
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        Validator.validatePositiveNumber(consultationFee, "Consultation Fee");
        this.consultationFee = consultationFee;
        touch();
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        Validator.validateNonNegativeNumber(experienceYears, "Experience Years");
        this.experienceYears = experienceYears;
        touch();
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
        touch();
    }

    @Override
    public String getSummary() {
        return String.format("Dr. %s [%s] | Spec: %s | Fee: $%.2f | Exp: %d yrs | Status: %s",
                getName(), getId(), specialization.getDisplayName(), consultationFee,
                experienceYears, isAvailable ? "Available" : "Busy");
    }

    @Override
    public void validate() {
        super.validate();
        Validator.validateNotNull(specialization, "Specialization");
        Validator.validatePositiveNumber(consultationFee, "Consultation Fee");
        Validator.validateNonNegativeNumber(experienceYears, "Experience Years");
    }

    @Override
    public boolean matches(String keyword) {
        if (super.matches(keyword)) return true;
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String lower = keyword.toLowerCase().trim();
        return specialization.getDisplayName().toLowerCase().contains(lower) ||
               specialization.name().toLowerCase().contains(lower);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(getId(), doctor.getId());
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

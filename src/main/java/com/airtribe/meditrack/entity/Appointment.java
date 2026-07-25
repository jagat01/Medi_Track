package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.util.DateUtil;
import com.airtribe.meditrack.util.Validator;
import java.time.LocalDateTime;

/**
 * Represents an Appointment in MediTrack.
 * Implements Cloneable with Deep Copy semantics (cloning nested Patient and Doctor objects).
 */
public class Appointment extends MedicalEntity implements Cloneable {
    private static final long serialVersionUID = 1L;

    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime appointmentDate;
    private AppointmentStatus status;
    private String reasonForVisit;
    private Bill bill;

    public Appointment() {
        super();
        this.status = AppointmentStatus.PENDING;
        this.appointmentDate = LocalDateTime.now().plusDays(1);
    }

    public Appointment(String appointmentId, Patient patient, Doctor doctor,
                       LocalDateTime appointmentDate, String reasonForVisit) {
        super(appointmentId);
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate != null ? appointmentDate : LocalDateTime.now().plusDays(1);
        this.status = AppointmentStatus.PENDING;
        this.reasonForVisit = reasonForVisit != null ? reasonForVisit : "General Consultation";
    }

    public String getAppointmentId() {
        return getId();
    }

    public void setAppointmentId(String appointmentId) {
        setId(appointmentId);
        this.appointmentId = appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        Validator.validateNotNull(patient, "Patient");
        this.patient = patient;
        touch();
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        Validator.validateNotNull(doctor, "Doctor");
        this.doctor = doctor;
        touch();
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        Validator.validateNotNull(appointmentDate, "Appointment Date");
        this.appointmentDate = appointmentDate;
        touch();
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        Validator.validateNotNull(status, "Appointment Status");
        this.status = status;
        touch();
    }

    public String getReasonForVisit() {
        return reasonForVisit;
    }

    public void setReasonForVisit(String reasonForVisit) {
        this.reasonForVisit = reasonForVisit;
        touch();
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
        touch();
    }

    @Override
    public String getSummary() {
        String pName = (patient != null) ? patient.getName() : "Unknown";
        String dName = (doctor != null) ? doctor.getName() : "Unknown";
        return String.format("Appt [%s] | Patient: %s | Doctor: Dr. %s | Date: %s | Status: %s | Reason: %s",
                getId(), pName, dName, DateUtil.formatDisplayDateTime(appointmentDate), status, reasonForVisit);
    }

    @Override
    public void validate() {
        Validator.validateStringNotEmpty(getId(), "Appointment ID");
        Validator.validateNotNull(patient, "Patient");
        Validator.validateNotNull(doctor, "Doctor");
        Validator.validateNotNull(appointmentDate, "Appointment Date");
    }

    /**
     * Deep Copy implementation for Appointment.
     * Clones nested Patient and Doctor objects as well as appointmentDate to avoid shared references.
     */
    @Override
    public Appointment clone() {
        try {
            Appointment cloned = (Appointment) super.clone();
            if (this.patient != null) {
                cloned.patient = this.patient.clone(); // Deep copy Patient
            }
            if (this.doctor != null) {
                // Doctor doesn't implement Cloneable directly, so we create a new Doctor instance with copied state
                cloned.doctor = new Doctor(
                        this.doctor.getDoctorId(),
                        this.doctor.getName(),
                        this.doctor.getAge(),
                        this.doctor.getGender(),
                        this.doctor.getContactNumber(),
                        this.doctor.getEmail(),
                        this.doctor.getSpecialization(),
                        this.doctor.getConsultationFee(),
                        this.doctor.getExperienceYears()
                );
            }
            if (this.appointmentDate != null) {
                cloned.appointmentDate = LocalDateTime.from(this.appointmentDate);
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning failed for Appointment: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return getSummary();
    }
}

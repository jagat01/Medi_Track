package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.enums.BillingType;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.observer.AppointmentSubject;
import com.airtribe.meditrack.strategy.BillFactory;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service managing Appointments, Billing integration, and Observer notifications.
 * Extends AppointmentSubject to notify observers on appointment state transitions.
 */
public class AppointmentService extends AppointmentSubject {

    private final DataStore<Appointment> appointmentStore;
    private final DataStore<Bill> billStore;

    public AppointmentService(DataStore<Appointment> appointmentStore, DataStore<Bill> billStore) {
        this.appointmentStore = appointmentStore;
        this.billStore = billStore;
    }

    public Appointment createAppointment(Patient patient, Doctor doctor, LocalDateTime appointmentDate, String reason, BillingType billingType) {
        String apptId = IdGenerator.getInstance().generateAppointmentId();
        Appointment appointment = new Appointment(apptId, patient, doctor, appointmentDate, reason);
        appointment.validate();

        // Generate Bill via BillFactory (Factory + Strategy Patterns)
        double extraCharges = patient.isEmergency() ? 200.0 : 0.0;
        Bill bill = BillFactory.createBill(apptId, doctor.getConsultationFee(), extraCharges, billingType);
        appointment.setBill(bill);

        appointmentStore.save(appointment);
        billStore.save(bill);

        // Notify Observers of creation
        notifyObservers(appointment, null, AppointmentStatus.PENDING);
        return appointment;
    }

    public Appointment getAppointmentById(String appointmentId) throws AppointmentNotFoundException {
        return appointmentStore.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found with ID: " + appointmentId));
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.findAll();
    }

    public void updateAppointmentStatus(String appointmentId, AppointmentStatus newStatus) throws AppointmentNotFoundException {
        Appointment appointment = getAppointmentById(appointmentId);
        AppointmentStatus oldStatus = appointment.getStatus();

        if (oldStatus == newStatus) return;

        appointment.setStatus(newStatus);
        appointmentStore.save(appointment);

        // Dispatch Observer Pattern event
        notifyObservers(appointment, oldStatus, newStatus);
    }

    public void cancelAppointment(String appointmentId) throws AppointmentNotFoundException {
        Appointment appointment = getAppointmentById(appointmentId);
        if (!appointment.getStatus().canBeCancelled()) {
            throw new IllegalStateException("Appointment " + appointmentId + " cannot be cancelled from state: " + appointment.getStatus());
        }
        updateAppointmentStatus(appointmentId, AppointmentStatus.CANCELLED);
    }

    // --- STREAM ANALYTICS & METRICS ---

    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentStore.findAll().stream()
                .filter(a -> a.getStatus() == status)
                .collect(Collectors.toList());
    }

    public Map<String, Long> getAppointmentsCountPerDoctor() {
        return appointmentStore.findAll().stream()
                .filter(a -> a.getDoctor() != null)
                .collect(Collectors.groupingBy(a -> "Dr. " + a.getDoctor().getName(), Collectors.counting()));
    }

    public double calculateTotalRevenue() {
        return billStore.findAll().stream()
                .filter(Bill::isPaid)
                .mapToDouble(Bill::calculateTotalAmount)
                .sum();
    }
}

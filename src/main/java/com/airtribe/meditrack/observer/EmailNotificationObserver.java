package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.enums.AppointmentStatus;

/**
 * Simulated Email Notification Observer sending notifications to patient and doctor.
 */
public class EmailNotificationObserver implements AppointmentObserver {

    @Override
    public void onAppointmentStatusChanged(Appointment appointment, AppointmentStatus oldStatus, AppointmentStatus newStatus) {
        if (appointment.getPatient() != null && appointment.getPatient().getEmail() != null) {
            System.out.println(" 📧 [SIMULATED EMAIL SENT] To: " + appointment.getPatient().getEmail() +
                               " | Subject: Appointment " + newStatus +
                               " | Body: Dear " + appointment.getPatient().getName() +
                               ", your appointment with Dr. " +
                               (appointment.getDoctor() != null ? appointment.getDoctor().getName() : "Doctor") +
                               " is now " + newStatus + ".");
        }
    }
}

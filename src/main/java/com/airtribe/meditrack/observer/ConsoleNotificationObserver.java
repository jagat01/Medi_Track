package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.enums.AppointmentStatus;

/**
 * Console Alert Observer for real-time terminal notifications.
 */
public class ConsoleNotificationObserver implements AppointmentObserver {

    @Override
    public void onAppointmentStatusChanged(Appointment appointment, AppointmentStatus oldStatus, AppointmentStatus newStatus) {
        String patientName = appointment.getPatient() != null ? appointment.getPatient().getName() : "Patient";
        String doctorName = appointment.getDoctor() != null ? appointment.getDoctor().getName() : "Doctor";

        System.out.println(" [ALERT OBSERVER] Appointment #" + appointment.getId() +
                           " (" + patientName + " w/ Dr. " + doctorName + ") changed from [" +
                           oldStatus + "] -> [" + newStatus + "]");
    }
}

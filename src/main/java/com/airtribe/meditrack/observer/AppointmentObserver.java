package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.enums.AppointmentStatus;

/**
 * Observer Pattern Interface for appointment state updates.
 */
public interface AppointmentObserver {

    /**
     * Triggered when an appointment status changes.
     *
     * @param appointment target appointment
     * @param oldStatus previous status
     * @param newStatus updated status
     */
    void onAppointmentStatusChanged(Appointment appointment, AppointmentStatus oldStatus, AppointmentStatus newStatus);
}

package com.airtribe.meditrack.observer;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.enums.AppointmentStatus;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract Subject class for Observer pattern.
 */
public abstract class AppointmentSubject {
    private final List<AppointmentObserver> observers = new ArrayList<>();

    public void registerObserver(AppointmentObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(AppointmentObserver observer) {
        observers.remove(observer);
    }

    protected void notifyObservers(Appointment appointment, AppointmentStatus oldStatus, AppointmentStatus newStatus) {
        for (AppointmentObserver observer : observers) {
            try {
                observer.onAppointmentStatusChanged(appointment, oldStatus, newStatus);
            } catch (Exception e) {
                System.err.println("[OBSERVER ERROR] Notification failed: " + e.getMessage());
            }
        }
    }
}

package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.exception.DoctorNotFoundException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

/**
 * Service managing Doctor operations.
 * Demonstrates Java 8 Streams, Lambdas, Comparators, and generic DataStore interaction.
 */
public class DoctorService {

    private final DataStore<Doctor> doctorStore;

    public DoctorService(DataStore<Doctor> doctorStore) {
        this.doctorStore = doctorStore;
    }

    public Doctor registerDoctor(String name, int age, String gender, String contactNumber,
                                 String email, Specialization specialization, double consultationFee, int experienceYears) {
        String id = IdGenerator.getInstance().generateDoctorId();
        Doctor doctor = new Doctor(id, name, age, gender, contactNumber, email, specialization, consultationFee, experienceYears);
        doctor.validate();
        doctorStore.save(doctor);
        System.out.println(" [DOCTOR REGISTERED] " + doctor.getSummary());
        return doctor;
    }

    public Doctor getDoctorById(String doctorId) {
        return doctorStore.findById(doctorId)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + doctorId));
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.findAll();
    }

    // --- STREAM & LAMBDA FEATURES ---

    public List<Doctor> filterBySpecialization(Specialization specialization) {
        return doctorStore.findAll().stream()
                .filter(d -> d.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }

    public List<Doctor> getAvailableDoctors() {
        return doctorStore.findAll().stream()
                .filter(Doctor::isAvailable)
                .sorted(Comparator.comparing(Doctor::getExperienceYears).reversed())
                .collect(Collectors.toList());
    }

    public double calculateAverageConsultationFee() {
        OptionalDouble avg = doctorStore.findAll().stream()
                .mapToDouble(Doctor::getConsultationFee)
                .average();
        return avg.orElse(0.0);
    }

    public List<Doctor> searchDoctors(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllDoctors();
        }
        String lower = keyword.toLowerCase().trim();
        return doctorStore.findAll().stream()
                .filter(d -> d.matches(lower))
                .collect(Collectors.toList());
    }
}

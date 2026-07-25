package com.airtribe.meditrack.util;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.enums.Specialization;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Utility for reading and writing domain data to CSV files.
 * Demonstrates File I/O, try-with-resources, String.split(","), and exception handling.
 */
public final class CSVUtil {

    private CSVUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated.");
    }

    // --- SAVE DOCTORS TO CSV ---
    public static void saveDoctorsToCSV(List<Doctor> doctors, String filePath) throws IOException {
        File file = new File(filePath);
        if (file.getParentFile() != null) file.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("id,name,age,gender,contactNumber,email,specialization,consultationFee,experienceYears,isAvailable\n");
            for (Doctor doc : doctors) {
                String line = String.format("%s,%s,%d,%s,%s,%s,%s,%.2f,%d,%b\n",
                        escapeCSV(doc.getDoctorId()),
                        escapeCSV(doc.getName()),
                        doc.getAge(),
                        escapeCSV(doc.getGender()),
                        escapeCSV(doc.getContactNumber()),
                        escapeCSV(doc.getEmail()),
                        doc.getSpecialization().name(),
                        doc.getConsultationFee(),
                        doc.getExperienceYears(),
                        doc.isAvailable());
                writer.write(line);
            }
        }
    }

    // --- LOAD DOCTORS FROM CSV ---
    public static List<Doctor> loadDoctorsFromCSV(String filePath) throws IOException {
        List<Doctor> doctors = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) return doctors;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String header = reader.readLine(); // Skip header
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length >= 10) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    String gender = parts[3].trim();
                    String contact = parts[4].trim();
                    String email = parts[5].trim();
                    Specialization spec = Specialization.fromString(parts[6].trim());
                    double fee = Double.parseDouble(parts[7].trim());
                    int exp = Integer.parseInt(parts[8].trim());
                    boolean avail = Boolean.parseBoolean(parts[9].trim());

                    Doctor doc = new Doctor(id, name, age, gender, contact, email, spec, fee, exp);
                    doc.setAvailable(avail);
                    doctors.add(doc);
                }
            }
        }
        return doctors;
    }

    // --- SAVE PATIENTS TO CSV ---
    public static void savePatientsToCSV(List<Patient> patients, String filePath) throws IOException {
        File file = new File(filePath);
        if (file.getParentFile() != null) file.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("id,name,age,gender,contactNumber,email,bloodGroup,isEmergency,medicalHistory\n");
            for (Patient pat : patients) {
                String historyStr = String.join(";", pat.getMedicalHistory());
                String line = String.format("%s,%s,%d,%s,%s,%s,%s,%b,%s\n",
                        escapeCSV(pat.getPatientId()),
                        escapeCSV(pat.getName()),
                        pat.getAge(),
                        escapeCSV(pat.getGender()),
                        escapeCSV(pat.getContactNumber()),
                        escapeCSV(pat.getEmail()),
                        escapeCSV(pat.getBloodGroup()),
                        pat.isEmergency(),
                        escapeCSV(historyStr));
                writer.write(line);
            }
        }
    }

    // --- LOAD PATIENTS FROM CSV ---
    public static List<Patient> loadPatientsFromCSV(String filePath) throws IOException {
        List<Patient> patients = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) return patients;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String header = reader.readLine(); // Skip header
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length >= 8) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    String gender = parts[3].trim();
                    String contact = parts[4].trim();
                    String email = parts[5].trim();
                    String blood = parts[6].trim();
                    boolean emergency = Boolean.parseBoolean(parts[7].trim());

                    Patient pat = new Patient(id, name, age, gender, contact, email, blood, emergency);

                    if (parts.length >= 9 && !parts[8].trim().isEmpty()) {
                        String[] records = parts[8].trim().split(";");
                        pat.setMedicalHistory(new ArrayList<>(Arrays.asList(records)));
                    }
                    patients.add(pat);
                }
            }
        }
        return patients;
    }

    // --- SAVE APPOINTMENTS TO CSV ---
    public static void saveAppointmentsToCSV(List<Appointment> appointments, String filePath) throws IOException {
        File file = new File(filePath);
        if (file.getParentFile() != null) file.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("id,patientId,doctorId,appointmentDate,status,reasonForVisit\n");
            for (Appointment apt : appointments) {
                String pId = apt.getPatient() != null ? apt.getPatient().getPatientId() : "N/A";
                String dId = apt.getDoctor() != null ? apt.getDoctor().getDoctorId() : "N/A";
                String line = String.format("%s,%s,%s,%s,%s,%s\n",
                        escapeCSV(apt.getAppointmentId()),
                        escapeCSV(pId),
                        escapeCSV(dId),
                        DateUtil.formatDateTime(apt.getAppointmentDate()),
                        apt.getStatus().name(),
                        escapeCSV(apt.getReasonForVisit()));
                writer.write(line);
            }
        }
    }

    // --- Helper CSV escaping ---
    private static String escapeCSV(String value) {
        if (value == null) return "";
        return value.replace(",", " ");
    }
}

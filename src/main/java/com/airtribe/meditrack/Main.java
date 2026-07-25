package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.enums.BillingType;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.exception.DoctorNotFoundException;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.exception.PatientNotFoundException;
import com.airtribe.meditrack.observer.ConsoleNotificationObserver;
import com.airtribe.meditrack.observer.EmailNotificationObserver;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.strategy.BillFactory;
import com.airtribe.meditrack.strategy.BillingStrategy;
import com.airtribe.meditrack.test.TestRunner;
import com.airtribe.meditrack.util.*;

import java.io.File;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Main Application Entry Point & Interactive Console UI.
 * Integrates all MediTrack components, services, patterns, and data persistence.
 */
public class Main {

    private final DataStore<Doctor> doctorStore;
    private final DataStore<Patient> patientStore;
    private final DataStore<Appointment> appointmentStore;
    private final DataStore<Bill> billStore;

    private final DoctorService doctorService;
    private final PatientService patientService;
    private final AppointmentService appointmentService;

    private final Scanner scanner;

    public Main() {
        this.doctorStore = new DataStore<>();
        this.patientStore = new DataStore<>();
        this.appointmentStore = new DataStore<>();
        this.billStore = new DataStore<>();

        this.doctorService = new DoctorService(doctorStore);
        this.patientService = new PatientService(patientStore);
        this.appointmentService = new AppointmentService(appointmentStore, billStore);

        // Register Observers for Appointment Events
        this.appointmentService.registerObserver(new ConsoleNotificationObserver());
        this.appointmentService.registerObserver(new EmailNotificationObserver());

        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main app = new Main();
        boolean autoLoad = false;

        // Parse Command-Line Arguments
        for (String arg : args) {
            if ("--test".equalsIgnoreCase(arg)) {
                System.out.println("Running Automated Test Suite via CLI arg --test...");
                TestRunner.main(args);
                return;
            } else if ("--loadData".equalsIgnoreCase(arg)) {
                autoLoad = true;
            }
        }

        System.out.println("========================================================================");
        System.out.println(" WELCOME TO " + Constants.APP_NAME + " (v" + Constants.APP_VERSION + ")");
        System.out.println(" Powered by Core Java, SOLID Design Patterns & Modular Architecture");
        System.out.println("========================================================================");

        if (autoLoad) {
            System.out.println("[CLI ARG] --loadData detected. Auto-loading persisted CSV data...");
            app.loadFromCSV();
        } else {
            app.initializeSampleData();
        }

        app.runMenuLoop();
    }

    private void initializeSampleData() {
        System.out.println("\n[SYSTEM INFO] Initializing default seed data...");

        Doctor d1 = doctorService.registerDoctor("Sarah Jenkins", 42, "Female", "+1555019283",
                "dr.jenkins@meditrack.com", Specialization.CARDIOLOGY, 1200.0, 16);
        Doctor d2 = doctorService.registerDoctor("Marcus Vance", 48, "Male", "+1555019284",
                "dr.vance@meditrack.com", Specialization.NEUROLOGY, 1500.0, 20);
        Doctor d3 = doctorService.registerDoctor("Elena Rostova", 36, "Female", "+1555019285",
                "dr.rostova@meditrack.com", Specialization.DERMATOLOGY, 800.0, 10);
        Doctor d4 = doctorService.registerDoctor("Arthur Pendelton", 52, "Male", "+1555019286",
                "dr.pendelton@meditrack.com", Specialization.GENERAL_PHYSICIAN, 500.0, 25);

        Patient p1 = patientService.registerPatient("Alice Smith", 29, "Female", "+1555029381",
                "alice.smith@example.com", "A+", false);
        p1.addMedicalRecord("Mild hypertension (2022)");

        Patient p2 = patientService.registerPatient("Robert Bruce", 68, "Male", "+1555029382",
                "robert.bruce@example.com", "O+", true);
        p2.addMedicalRecord("Type 2 Diabetes, Joint Stiffness");

        Patient p3 = patientService.registerPatient("Chloe Bennett", 12, "Female", "+1555029383",
                "chloe.parents@example.com", "B+", false);
        p3.addMedicalRecord("Seasonal Allergies");

        // Seed Appointments
        appointmentService.createAppointment(p1, d1, LocalDateTime.now().plusDays(1).withHour(10).withMinute(0), "Routine Cardiac Screening", BillingType.STANDARD);
        appointmentService.createAppointment(p2, d2, LocalDateTime.now().plusDays(2).withHour(14).withMinute(30), "Migraine Consultation", BillingType.SENIOR_CITIZEN);

        System.out.println(" Seed data loaded successfully.\n");
    }

    private void runMenuLoop() {
        boolean exit = false;
        while (!exit) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleDoctorMenu();
                    break;
                case "2":
                    handlePatientMenu();
                    break;
                case "3":
                    handleAppointmentMenu();
                    break;
                case "4":
                    handleBillingMenu();
                    break;
                case "5":
                    handleAISymptomChecker();
                    break;
                case "6":
                    handleAnalyticsAndReports();
                    break;
                case "7":
                    handlePersistenceMenu();
                    break;
                case "8":
                    TestRunner.main(new String[]{});
                    break;
                case "9":
                    exit = true;
                    System.out.println("\nSaving system state and exiting. Thank you for using MediTrack!");
                    saveToCSV();
                    break;
                default:
                    System.out.println("❌ Invalid option. Please enter a number between 1 and 9.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n========================================================================");
        System.out.println("                         MAIN NAVIGATION MENU                           ");
        System.out.println("========================================================================");
        System.out.println(" 1. Doctor Management (Register, List, Search, Specialization Filter)");
        System.out.println(" 2. Patient Management (Register, List, Overloaded Search, Deep Copy)");
        System.out.println(" 3. Appointment Management (Schedule, View, Update Status, Cancel)");
        System.out.println(" 4. Billing & Financials (Payable, Factory, Strategy Patterns)");
        System.out.println(" 5. AI Symptom Checker & Smart Doctor Recommendation Engine");
        System.out.println(" 6. Java 8 Streams Analytics & Clinic Reports");
        System.out.println(" 7. File I/O Data Persistence (CSV & Binary Serialization)");
        System.out.println(" 8. Run Full Manual Unit & Integration Test Suite");
        System.out.println(" 9. Exit Application");
        System.out.println("========================================================================");
        System.out.print("Select Menu Option (1-9): ");
    }

    // --- 1. DOCTOR MENU ---
    private void handleDoctorMenu() {
        System.out.println("\n--- DOCTOR MANAGEMENT ---");
        System.out.println(" 1. Register New Doctor");
        System.out.println(" 2. View All Doctors");
        System.out.println(" 3. Filter Doctors by Specialization");
        System.out.println(" 4. Search Doctor by Keyword");
        System.out.print("Choice: ");
        String ch = scanner.nextLine().trim();

        try {
            if ("1".equals(ch)) {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Enter Age: ");
                int age = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Enter Gender: ");
                String gender = scanner.nextLine().trim();
                System.out.print("Enter Contact Phone: ");
                String phone = scanner.nextLine().trim();
                System.out.print("Enter Email: ");
                String email = scanner.nextLine().trim();

                System.out.println("Available Specializations:");
                for (Specialization s : Specialization.values()) {
                    System.out.println(" - " + s.name());
                }
                System.out.print("Select Specialization: ");
                Specialization spec = Specialization.fromString(scanner.nextLine().trim());

                System.out.print("Enter Base Consultation Fee ($): ");
                double fee = Double.parseDouble(scanner.nextLine().trim());
                System.out.print("Enter Years of Experience: ");
                int exp = Integer.parseInt(scanner.nextLine().trim());

                doctorService.registerDoctor(name, age, gender, phone, email, spec, fee, exp);

            } else if ("2".equals(ch)) {
                System.out.println("\n=== ALL REGISTERED DOCTORS ===");
                doctorService.getAllDoctors().forEach(d -> System.out.println(" - " + d.getSummary()));
            } else if ("3".equals(ch)) {
                System.out.print("Enter Specialization Name (e.g. CARDIOLOGY): ");
                Specialization spec = Specialization.fromString(scanner.nextLine().trim());
                List<Doctor> docs = doctorService.filterBySpecialization(spec);
                System.out.println("\nDoctors in " + spec.getDisplayName() + ":");
                docs.forEach(d -> System.out.println(" - " + d.getSummary()));
            } else if ("4".equals(ch)) {
                System.out.print("Enter Search Keyword: ");
                String kw = scanner.nextLine().trim();
                doctorService.searchDoctors(kw).forEach(d -> System.out.println(" - " + d.getSummary()));
            }
        } catch (Exception e) {
            System.err.println("❌ Error in Doctor Management: " + e.getMessage());
        }
    }

    // --- 2. PATIENT MENU ---
    private void handlePatientMenu() {
        System.out.println("\n--- PATIENT MANAGEMENT ---");
        System.out.println(" 1. Register New Patient");
        System.out.println(" 2. View All Patients");
        System.out.println(" 3. Overloaded Search: By ID");
        System.out.println(" 4. Overloaded Search: By Name");
        System.out.println(" 5. Overloaded Search: By Age Range");
        System.out.println(" 6. Perform Deep Copy Clone of Patient Record");
        System.out.print("Choice: ");
        String ch = scanner.nextLine().trim();

        try {
            if ("1".equals(ch)) {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Enter Age: ");
                int age = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Enter Gender: ");
                String gender = scanner.nextLine().trim();
                System.out.print("Enter Contact Phone: ");
                String phone = scanner.nextLine().trim();
                System.out.print("Enter Email: ");
                String email = scanner.nextLine().trim();
                System.out.print("Enter Blood Group (e.g. O+, A-): ");
                String blood = scanner.nextLine().trim();
                System.out.print("Is Emergency Case? (true/false): ");
                boolean emergency = Boolean.parseBoolean(scanner.nextLine().trim());

                patientService.registerPatient(name, age, gender, phone, email, blood, emergency);

            } else if ("2".equals(ch)) {
                System.out.println("\n=== ALL REGISTERED PATIENTS ===");
                patientService.getAllPatients().forEach(p -> System.out.println(" - " + p.getSummary()));
            } else if ("3".equals(ch)) {
                System.out.print("Enter Patient ID (e.g. PAT-101): ");
                Patient p = patientService.searchPatient(scanner.nextLine().trim());
                System.out.println("Found: " + p.getSummary());
            } else if ("4".equals(ch)) {
                System.out.print("Enter Patient Name: ");
                List<Patient> list = patientService.searchPatient(scanner.nextLine().trim(), false);
                list.forEach(p -> System.out.println(" - " + p.getSummary()));
            } else if ("5".equals(ch)) {
                System.out.print("Enter Min Age: ");
                int minAge = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Enter Max Age: ");
                int maxAge = Integer.parseInt(scanner.nextLine().trim());
                patientService.searchPatient(minAge, maxAge).forEach(p -> System.out.println(" - " + p.getSummary()));
            } else if ("6".equals(ch)) {
                System.out.print("Enter Patient ID to clone: ");
                String pid = scanner.nextLine().trim();
                Patient cloned = patientService.clonePatientRecord(pid);
                System.out.println("Cloned Record Summary: " + cloned.getSummary());
            }
        } catch (Exception e) {
            System.err.println("❌ Error in Patient Management: " + e.getMessage());
        }
    }

    // --- 3. APPOINTMENT MENU ---
    private void handleAppointmentMenu() {
        System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
        System.out.println(" 1. Schedule New Appointment");
        System.out.println(" 2. View All Appointments");
        System.out.println(" 3. Update Appointment Status (Triggers Observer Alerts)");
        System.out.println(" 4. Cancel Appointment");
        System.out.print("Choice: ");
        String ch = scanner.nextLine().trim();

        try {
            if ("1".equals(ch)) {
                System.out.print("Enter Patient ID: ");
                Patient patient = patientService.getPatientById(scanner.nextLine().trim());

                System.out.print("Enter Doctor ID: ");
                Doctor doctor = doctorService.getDoctorById(scanner.nextLine().trim());

                System.out.print("Enter Reason for Visit: ");
                String reason = scanner.nextLine().trim();

                System.out.println("Select Billing Strategy Type:");
                System.out.println(" 1. STANDARD");
                System.out.println(" 2. INSURANCE (30% Discount)");
                System.out.println(" 3. SENIOR_CITIZEN (20% Discount)");
                System.out.print("Choice: ");
                String btype = scanner.nextLine().trim();
                BillingType type = "2".equals(btype) ? BillingType.INSURANCE :
                                   "3".equals(btype) ? BillingType.SENIOR_CITIZEN : BillingType.STANDARD;

                LocalDateTime apptTime = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0);
                appointmentService.createAppointment(patient, doctor, apptTime, reason, type);

            } else if ("2".equals(ch)) {
                System.out.println("\n=== ALL APPOINTMENTS ===");
                appointmentService.getAllAppointments().forEach(a -> System.out.println(" - " + a.getSummary()));
            } else if ("3".equals(ch)) {
                System.out.print("Enter Appointment ID: ");
                String apptId = scanner.nextLine().trim();
                System.out.println("Select Status: 1. CONFIRMED  2. COMPLETED  3. CANCELLED");
                String s = scanner.nextLine().trim();
                AppointmentStatus status = "1".equals(s) ? AppointmentStatus.CONFIRMED :
                                            "2".equals(s) ? AppointmentStatus.COMPLETED : AppointmentStatus.CANCELLED;

                appointmentService.updateAppointmentStatus(apptId, status);
            } else if ("4".equals(ch)) {
                System.out.print("Enter Appointment ID to cancel: ");
                appointmentService.cancelAppointment(scanner.nextLine().trim());
            }
        } catch (Exception e) {
            System.err.println("❌ Error in Appointment Management: " + e.getMessage());
        }
    }

    // --- 4. BILLING MENU ---
    private void handleBillingMenu() {
        System.out.println("\n--- BILLING & FINANCIAL MANAGEMENT ---");
        System.out.println(" 1. View All Bills & Payment Summaries");
        System.out.println(" 2. Process Payment for a Bill");
        System.out.println(" 3. Strategy Pattern Comparison Showcase");
        System.out.print("Choice: ");
        String ch = scanner.nextLine().trim();

        try {
            if ("1".equals(ch)) {
                System.out.println("\n=== BILLING RECORDS ===");
                billStore.findAll().forEach(b -> System.out.println(" - " + b.getPaymentDetails()));
            } else if ("2".equals(ch)) {
                System.out.print("Enter Bill ID (e.g. BIL-5001): ");
                String billId = scanner.nextLine().trim();
                Bill bill = billStore.findById(billId).orElseThrow(() -> new InvalidDataException("Bill not found: " + billId));

                System.out.print("Enter Payment Mode (Cash / Credit Card / Insurance Claim): ");
                String mode = scanner.nextLine().trim();
                bill.processPayment(mode);
                System.out.println("\nPayment successfully processed!");
                System.out.println(bill.printReceipt());
            } else if ("3".equals(ch)) {
                System.out.println("\n=== STRATEGY PATTERN COMPARISON (Base Fee: $1000.00) ===");
                double base = 1000.0;
                for (BillingType bt : BillingType.values()) {
                    BillingStrategy strategy = BillFactory.getStrategy(bt);
                    double total = strategy.calculateTotal(base, 0, Constants.TAX_RATE);
                    System.out.printf(" %-35s -> Total Payable: $%.2f%n", strategy.getStrategyName(), total);
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error in Billing Management: " + e.getMessage());
        }
    }

    // --- 5. AI SYMPTOM CHECKER ---
    private void handleAISymptomChecker() {
        System.out.println("\n--- AI SYMPTOM CHECKER & DOCTOR RECOMMENDATION ENGINE ---");
        System.out.print("Describe patient symptoms (e.g. 'chest pain', 'skin rash', 'joint pain'): ");
        String symptoms = scanner.nextLine().trim();

        Specialization spec = AIHelper.analyzeSymptoms(symptoms);
        System.out.println("\n🤖 [AI ANALYSIS RESULT] Recommended Specialization: " + spec.getDisplayName() + " (" + spec.getDescription() + ")");

        List<Doctor> recommended = AIHelper.recommendDoctorsForSymptoms(doctorStore.findAll(), symptoms);
        System.out.println("\nTop Recommended Available Doctors:");
        if (recommended.isEmpty()) {
            System.out.println(" No available doctor found matching criteria. Defaulting to General Physicians.");
        } else {
            recommended.forEach(d -> System.out.println(" ⭐ " + d.getSummary()));
        }

        System.out.println("\nSuggested Immediate Appointment Slots:");
        AIHelper.suggestAppointmentSlots().forEach(slot -> System.out.println(" 📅 " + DateUtil.formatDisplayDateTime(slot)));
    }

    // --- 6. ANALYTICS & REPORTS ---
    private void handleAnalyticsAndReports() {
        System.out.println("\n=== JAVA 8 STREAMS CLINIC ANALYTICS ===");
        System.out.printf(" Average Consultation Fee Across Doctors : $%.2f%n", doctorService.calculateAverageConsultationFee());
        System.out.printf(" Total Settled Revenue                    : $%.2f%n", appointmentService.calculateTotalRevenue());

        System.out.println("\nAppointments Count Per Doctor:");
        appointmentService.getAppointmentsCountPerDoctor().forEach((doc, count) ->
                System.out.printf(" - %-30s : %d appointment(s)%n", doc, count));
    }

    // --- 7. PERSISTENCE MENU ---
    private void handlePersistenceMenu() {
        System.out.println("\n--- PERSISTENCE & FILE I/O ---");
        System.out.println(" 1. Export Data to CSV Files");
        System.out.println(" 2. Import Data from CSV Files");
        System.out.println(" 3. Save State via Java Serialization (.ser)");
        System.out.println(" 4. Load State via Java Deserialization (.ser)");
        System.out.print("Choice: ");
        String ch = scanner.nextLine().trim();

        if ("1".equals(ch)) {
            saveToCSV();
        } else if ("2".equals(ch)) {
            loadFromCSV();
        } else if ("3".equals(ch)) {
            saveBinaryState();
        } else if ("4".equals(ch)) {
            loadBinaryState();
        }
    }

    private void saveToCSV() {
        try {
            CSVUtil.saveDoctorsToCSV(doctorStore.findAll(), Constants.DOCTORS_CSV);
            CSVUtil.savePatientsToCSV(patientStore.findAll(), Constants.PATIENTS_CSV);
            CSVUtil.saveAppointmentsToCSV(appointmentStore.findAll(), Constants.APPOINTMENTS_CSV);
            System.out.println(" System data successfully exported to CSV files in: " + Constants.DATA_DIR);
        } catch (Exception e) {
            System.err.println("❌ CSV Export failed: " + e.getMessage());
        }
    }

    private void loadFromCSV() {
        try {
            List<Doctor> doctors = CSVUtil.loadDoctorsFromCSV(Constants.DOCTORS_CSV);
            doctors.forEach(doctorStore::save);

            List<Patient> patients = CSVUtil.loadPatientsFromCSV(Constants.PATIENTS_CSV);
            patients.forEach(patientStore::save);

            System.out.println(" Loaded " + doctors.size() + " doctor(s) and " + patients.size() + " patient(s) from CSV.");
        } catch (Exception e) {
            System.err.println("❌ CSV Import failed: " + e.getMessage());
        }
    }

    private void saveBinaryState() {
        try {
            SerializationUtil.serialize(doctorStore, Constants.DATA_SER);
            System.out.println(" Binary state saved to " + Constants.DATA_SER);
        } catch (Exception e) {
            System.err.println("❌ Binary serialization failed: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadBinaryState() {
        try {
            DataStore<Doctor> loadedDocs = SerializationUtil.deserialize(Constants.DATA_SER);
            loadedDocs.findAll().forEach(doctorStore::save);
            System.out.println(" Successfully loaded serialized state.");
        } catch (Exception e) {
            System.err.println("❌ Deserialization failed: " + e.getMessage());
        }
    }
}

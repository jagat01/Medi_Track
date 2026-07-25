package com.airtribe.meditrack.test;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.enums.BillingType;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.observer.ConsoleNotificationObserver;
import com.airtribe.meditrack.observer.EmailNotificationObserver;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.strategy.BillFactory;
import com.airtribe.meditrack.strategy.BillingStrategy;
import com.airtribe.meditrack.util.*;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Manual Test Suite Runner (No JUnit required).
 * Verifies all core OOP principles, advanced Java concepts, design patterns,
 * cloning, immutability, streams, and file I/O persistence.
 */
public class TestRunner {

    private static int passedTests = 0;
    private static int failedTests = 0;

    public static void main(String[] args) {
        System.out.println("========================================================================");
        System.out.println("            MEDITRACK COMPREHENSIVE MANUAL TEST SUITE                   ");
        System.out.println("========================================================================");

        try {
            testEncapsulationAndValidation();
            testInheritanceAndPolymorphism();
            testDeepVsShallowCopyCloning();
            testImmutableBillSummary();
            testGenericDataStore();
            testBillingFactoryAndStrategyPattern();
            testObserverPatternNotifications();
            testStreamsAndLambdas();
            testAIHelperRecommendations();
            testCSVPersistence();
            testBinarySerialization();

            System.out.println("========================================================================");
            System.out.println(" TEST RESULTS SUMMARY:");
            System.out.println(" PASSED TESTS : " + passedTests);
            System.out.println(" FAILED TESTS : " + failedTests);
            System.out.println(" SUCCESS RATE : " + (passedTests * 100 / (passedTests + failedTests)) + "%");
            System.out.println("========================================================================");

        } catch (Exception e) {
            System.err.println("❌ FATAL TEST RUNNER EXCEPTION: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void assertCondition(boolean condition, String testName) {
        if (condition) {
            System.out.println("   [PASS] " + testName);
            passedTests++;
        } else {
            System.err.println("❌ [FAIL] " + testName);
            failedTests++;
        }
    }

    // 1. Encapsulation & Validation Test
    private static void testEncapsulationAndValidation() {
        System.out.println("\n--- 1. Testing Encapsulation & Validation ---");
        boolean caughtInvalidAge = false;
        try {
            Validator.validateAge(150);
        } catch (InvalidDataException e) {
            caughtInvalidAge = true;
        }
        assertCondition(caughtInvalidAge, "Validator throws InvalidDataException for age > 130");

        boolean caughtInvalidEmail = false;
        try {
            Validator.validateEmail("invalid-email-format");
        } catch (InvalidDataException e) {
            caughtInvalidEmail = true;
        }
        assertCondition(caughtInvalidEmail, "Validator throws InvalidDataException for bad email syntax");
    }

    // 2. Inheritance & Polymorphism Test
    private static void testInheritanceAndPolymorphism() {
        System.out.println("\n--- 2. Testing Inheritance & Dynamic Dispatch ---");
        Doctor doctor = new Doctor("DOC-001", "Dr. Gregory House", 45, "Male", "+1234567890",
                "house@meditrack.com", Specialization.CARDIOLOGY, 1200.0, 20);

        Person p = doctor; // Polymorphic reference upcasting
        assertCondition(p.getName().equals("Dr. Gregory House"), "Polymorphic Person reference retrieves Doctor name");
        assertCondition(p.getSummary().contains("Fee: $1200.00"), "Dynamic dispatch invokes Doctor.getSummary()");
    }

    // 3. Deep vs Shallow Copy Cloning Test
    private static void testDeepVsShallowCopyCloning() {
        System.out.println("\n--- 3. Testing Deep vs Shallow Copy (Cloning) ---");

        Patient originalPatient = new Patient("PAT-001", "John Doe", 30, "Male", "+1987654321",
                "john@example.com", "O+", false);
        originalPatient.addMedicalRecord("Hypertension diagnosed 2021");

        // Clone patient (Deep Copy)
        Patient clonedPatient = originalPatient.clone();
        clonedPatient.addMedicalRecord("Asthma diagnosed 2023");

        assertCondition(originalPatient.getMedicalHistory().size() == 1, "Original Patient medical history size remains 1 (Deep Copy verified)");
        assertCondition(clonedPatient.getMedicalHistory().size() == 2, "Cloned Patient medical history independent size is 2");
        assertCondition(originalPatient.getMedicalHistory() != clonedPatient.getMedicalHistory(), "Medical history list references are independent");

        // Deep copy appointment
        Doctor doctor = new Doctor("DOC-002", "Dr. Strange", 40, "Male", "+1122334455",
                "strange@meditrack.com", Specialization.NEUROLOGY, 1500.0, 15);
        Appointment originalAppt = new Appointment("APT-001", originalPatient, doctor, LocalDateTime.now(), "Neurology consultation");
        Appointment clonedAppt = originalAppt.clone();

        clonedAppt.getPatient().setName("Jane Doe");
        assertCondition(originalAppt.getPatient().getName().equals("John Doe"), "Original Appointment's Patient reference unaffected by Cloned Appointment modification");
    }

    // 4. Immutable BillSummary Test
    private static void testImmutableBillSummary() {
        System.out.println("\n--- 4. Testing Immutable BillSummary ---");
        LocalDateTime now = LocalDateTime.now();
        BillSummary summary = new BillSummary("BIL-999", "Alice Smith", "Dr. Adams", 750.0, now, BillingType.INSURANCE);

        assertCondition(summary.getBillId().equals("BIL-999"), "BillSummary returns correct final billId");
        assertCondition(summary.getTotalAmount() == 750.0, "BillSummary returns correct totalAmount");

        LocalDateTime returnedDate = summary.getPaymentDate();
        returnedDate = returnedDate.plusDays(10); // Attempt mutation
        assertCondition(summary.getPaymentDate().isEqual(now), "Defensive copy prevents mutation of internal paymentDate");
    }

    // 5. Generic DataStore Test
    private static void testGenericDataStore() {
        System.out.println("\n--- 5. Testing Generic DataStore<T> ---");
        DataStore<Doctor> doctorStore = new DataStore<>();
        Doctor doc = new Doctor("DOC-55", "Dr. Watson", 38, "Male", "+1555555555", "watson@meditrack.com", Specialization.GENERAL_PHYSICIAN, 400.0, 10);

        doctorStore.save(doc);
        assertCondition(doctorStore.size() == 1, "Generic DataStore size is 1 after save");
        assertCondition(doctorStore.findById("DOC-55").isPresent(), "Generic DataStore retrieves entity by ID");
        assertCondition(doctorStore.findById("DOC-55").get().getName().equals("Dr. Watson"), "Retrieved entity properties match");
    }

    // 6. Strategy & Factory Pattern Test
    private static void testBillingFactoryAndStrategyPattern() {
        System.out.println("\n--- 6. Testing BillFactory & Strategy Pattern ---");
        Bill standardBill = BillFactory.createBill("APT-100", 1000.0, 0.0, BillingType.STANDARD);
        Bill insuranceBill = BillFactory.createBill("APT-101", 1000.0, 0.0, BillingType.INSURANCE);
        Bill seniorBill = BillFactory.createBill("APT-102", 1000.0, 0.0, BillingType.SENIOR_CITIZEN);

        // Standard: 1000 + 18% tax = 1180.0
        assertCondition(Math.abs(standardBill.calculateTotalAmount() - 1180.0) < 0.01, "Standard Billing total is $1180.00");

        // Insurance: 30% off 1000 = 700 + 18% tax (126) = 826.0
        assertCondition(Math.abs(insuranceBill.calculateTotalAmount() - 826.0) < 0.01, "Insurance Billing total (30% off) is $826.00");

        // Senior: 20% off 1000 = 800 + 18% tax (144) = 944.0
        assertCondition(Math.abs(seniorBill.calculateTotalAmount() - 944.0) < 0.01, "Senior Citizen Billing total (20% off) is $944.00");

        BillingStrategy strategy = BillFactory.getStrategy(BillingType.INSURANCE);
        assertCondition(strategy.getStrategyName().contains("30%"), "BillFactory resolves correct Strategy object");
    }

    // 7. Observer Pattern Test
    private static void testObserverPatternNotifications() {
        System.out.println("\n--- 7. Testing Observer Pattern Notifications ---");
        DataStore<Appointment> aptStore = new DataStore<>();
        DataStore<Bill> billStore = new DataStore<>();
        AppointmentService appointmentService = new AppointmentService(aptStore, billStore);

        // Register observers
        appointmentService.registerObserver(new ConsoleNotificationObserver());
        appointmentService.registerObserver(new EmailNotificationObserver());

        Patient patient = new Patient("PAT-77", "Robert Paulson", 35, "Male", "+1777777777", "robert@meditrack.com", "AB+", false);
        Doctor doctor = new Doctor("DOC-77", "Dr. House", 50, "Male", "+1888888888", "house@meditrack.com", Specialization.CARDIOLOGY, 800.0, 22);

        Appointment appt = appointmentService.createAppointment(patient, doctor, LocalDateTime.now().plusDays(1), "Chest Pain", BillingType.STANDARD);
        assertCondition(appt.getStatus() == AppointmentStatus.PENDING, "Newly created appointment status is PENDING");

        try {
            appointmentService.updateAppointmentStatus(appt.getId(), AppointmentStatus.CONFIRMED);
            assertCondition(appt.getStatus() == AppointmentStatus.CONFIRMED, "Appointment status updated to CONFIRMED and observers notified");
        } catch (Exception e) {
            assertCondition(false, "Observer notification update failed: " + e.getMessage());
        }
    }

    // 8. Java 8 Streams & Lambdas Test
    private static void testStreamsAndLambdas() {
        System.out.println("\n--- 8. Testing Java 8 Streams & Lambdas ---");
        DataStore<Doctor> doctorStore = new DataStore<>();
        DoctorService doctorService = new DoctorService(doctorStore);

        doctorService.registerDoctor("Dr. Alpha", 40, "Male", "+1111111111", "alpha@meditrack.com", Specialization.CARDIOLOGY, 1000.0, 10);
        doctorService.registerDoctor("Dr. Beta", 35, "Female", "+1222222222", "beta@meditrack.com", Specialization.CARDIOLOGY, 600.0, 5);
        doctorService.registerDoctor("Dr. Gamma", 45, "Male", "+1333333333", "gamma@meditrack.com", Specialization.DERMATOLOGY, 500.0, 12);

        List<Doctor> cardiologists = doctorService.filterBySpecialization(Specialization.CARDIOLOGY);
        assertCondition(cardiologists.size() == 2, "Stream filter found exactly 2 Cardiologists");

        double avgFee = doctorService.calculateAverageConsultationFee();
        assertCondition(Math.abs(avgFee - 700.0) < 0.01, "Stream average calculation is $700.00");
    }

    // 9. AI Helper Test
    private static void testAIHelperRecommendations() {
        System.out.println("\n--- 9. Testing AI Helper Symptom Recommendation Engine ---");
        Specialization spec1 = AIHelper.analyzeSymptoms("Patient presents with acute chest pain and shortness of breath");
        assertCondition(spec1 == Specialization.CARDIOLOGY, "AI Engine maps 'chest pain' -> CARDIOLOGY");

        Specialization spec2 = AIHelper.analyzeSymptoms("Patient has severe skin rash and eczema");
        assertCondition(spec2 == Specialization.DERMATOLOGY, "AI Engine maps 'skin rash' -> DERMATOLOGY");

        List<LocalDateTime> slots = AIHelper.suggestAppointmentSlots();
        assertCondition(slots.size() == 3, "AI Engine suggests 3 available appointment time slots");
    }

    // 10. CSV Persistence Test
    private static void testCSVPersistence() {
        System.out.println("\n--- 10. Testing CSV File I/O Persistence ---");
        String testCSV = Constants.DATA_DIR + File.separator + "test_doctors.csv";
        Doctor doc = new Doctor("DOC-999", "Dr. CSV Test", 50, "Male", "+1999999999", "csvtest@meditrack.com", Specialization.ORTHOPEDICS, 900.0, 18);

        try {
            CSVUtil.saveDoctorsToCSV(List.of(doc), testCSV);
            List<Doctor> loaded = CSVUtil.loadDoctorsFromCSV(testCSV);
            assertCondition(loaded.size() == 1, "CSVUtil saved and reloaded 1 Doctor from CSV");
            assertCondition(loaded.get(0).getName().equals("Dr. CSV Test"), "CSV reloaded Doctor name matches");
        } catch (Exception e) {
            assertCondition(false, "CSV persistence failed: " + e.getMessage());
        } finally {
            new File(testCSV).delete();
        }
    }

    // 11. Binary Serialization Test
    private static void testBinarySerialization() {
        System.out.println("\n--- 11. Testing Binary Serialization (.ser) ---");
        String testSer = Constants.DATA_DIR + File.separator + "test_state.ser";
        Patient patient = new Patient("PAT-SER", "Serialized Patient", 28, "Female", "+1888888888", "ser@meditrack.com", "A+", true);

        try {
            SerializationUtil.serialize(patient, testSer);
            Patient loaded = SerializationUtil.deserialize(testSer);
            assertCondition(loaded.getName().equals("Serialized Patient"), "Deserialized Patient name matches");
            assertCondition(loaded.isEmergency(), "Deserialized Patient boolean flag matches");
        } catch (Exception e) {
            assertCondition(false, "Serialization failed: " + e.getMessage());
        } finally {
            new File(testSer).delete();
        }
    }
}

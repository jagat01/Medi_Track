# 🏥 MediTrack — Core Java Clinic & Appointment Management System

![Java 17+](https://img.shields.io/badge/Java-17%2B-orange.svg)
![Architecture-Modular](https://img.shields.io/badge/Architecture-Modular%20OOP-blue.svg)
![Design%20Patterns](https://img.shields.io/badge/Design%20Patterns-Singleton%20%7C%20Factory%20%7C%20Strategy%20%7C%20Observer-green.svg)
![Build-Maven](https://img.shields.io/badge/Build-Maven-red.svg)

## 📌 Executive Summary
**MediTrack** is a modular, production-grade Core Java **Clinic & Appointment Management System**. It models doctors, patients, appointment lifecycles, and financial billing while demonstrating OOP design principles, SOLID guidelines, Java 8 Streams, custom exception handling, deep-copy cloning, immutability, design patterns, file I/O persistence, and an AI symptom recommendation engine.

---

## 🎯 Learning Objectives & Grading Breakdown Matrix

| Rubric Category | Points | Implementation Highlights & Source Code Files |
| :--- | :--- | :--- |
| **1. Environment Setup & JVM Understanding** | 10 pts | [JVM_Report.md](file:///C:/Users/jagat/IdeaProjects/Medi_Track/docs/JVM_Report.md), [Setup_Instructions.md](file:///C:/Users/jagat/IdeaProjects/Medi_Track/docs/Setup_Instructions.md). JVM Internals (Class Loader, Metaspace, Heap, Execution Engine, WORA). |
| **2. Package Structure & Java Basics** | 10 pts | Base package `com.airtribe.meditrack`. Static blocks in [Constants.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/constants/Constants.java) and [AIHelper.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/AIHelper.java). Access modifiers (`public`, `protected`, `private`). |
| **3. Core OOP Implementation** | 35 pts | Encapsulation via [Validator.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/Validator.java). Inheritance chain: `MedicalEntity` -> `Person` -> `Doctor`/`Patient`. Overloading in `PatientService`. Overriding `getSummary()` / `calculateTotalAmount()`. |
| **Advanced OOP Additions** | Included | Deep vs Shallow Copy in [Patient.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/entity/Patient.java) and [Appointment.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/entity/Appointment.java). Immutable [BillSummary.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/entity/BillSummary.java). Enums: `Specialization`, `AppointmentStatus`, `BillingType`. |
| **4. Application Logic** | 15 pts | Full CRUD for Patients & Doctors. Appointment lifecycle, dynamic search, generic container [DataStore.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/DataStore.java), menu UI in [Main.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/Main.java). |
| **5. Bonus A: File I/O & Persistence** | 10 pts | [CSVUtil.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/CSVUtil.java) (`try-with-resources`, `String.split(",")`) & [SerializationUtil.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/SerializationUtil.java). `--loadData` CLI arg. |
| **5. Bonus B: Design Patterns** | 10 pts | **Singleton** ([IdGenerator.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/IdGenerator.java)), **Factory** & **Strategy** ([BillFactory.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/strategy/BillFactory.java)), **Observer** ([AppointmentSubject.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/observer/AppointmentSubject.java)). |
| **5. Bonus C: AI Feature** | 10 pts | [AIHelper.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/util/AIHelper.java) symptom matching, doctor recommendation, auto slot suggestions. |
| **5. Bonus D: Streams & Lambdas** | 10 pts | Filtering, mapping, average fee calculation, appointment counting per doctor in services. |
| **Testing & Docs** | 100% Complete | Manual unit test suite in [TestRunner.java](file:///C:/Users/jagat/IdeaProjects/Medi_Track/src/main/java/com/airtribe/meditrack/test/TestRunner.java). [Design_Decisions.md](file:///C:/Users/jagat/IdeaProjects/Medi_Track/docs/Design_Decisions.md). |

---

## 📂 Project Architecture

```
Medi_Track/
├── pom.xml
├── README.md
├── docs/
│   ├── JVM_Report.md
│   ├── Setup_Instructions.md
│   └── Design_Decisions.md
└── src/
    └── main/
        └── java/
            └── com/airtribe/meditrack/
                ├── Main.java                      # Interactive Console UI & CLI Arguments
                ├── constants/
                │   └── Constants.java             # Tax rates, file paths & static config
                ├── entity/
                │   ├── MedicalEntity.java         # Abstract base class
                │   ├── Person.java                # Abstract human class
                │   ├── Doctor.java                # Doctor domain model
                │   ├── Patient.java               # Patient domain model (Cloneable)
                │   ├── Appointment.java           # Appointment entity (Cloneable)
                │   ├── Bill.java                  # Financial bill (Implements Payable)
                │   └── BillSummary.java           # Immutable value object
                ├── enums/
                │   ├── Specialization.java        # Medical domains & fee multipliers
                │   ├── AppointmentStatus.java     # Lifecycle statuses
                │   └── BillingType.java           # Billing strategy types
                ├── exception/
                │   ├── AppointmentNotFoundException.java
                │   ├── DoctorNotFoundException.java
                │   ├── PatientNotFoundException.java
                │   └── InvalidDataException.java
                ├── interfaces/
                │   ├── Payable.java               # Payment processing contract
                │   └── Searchable.java            # Generic search contract
                ├── observer/
                │   ├── AppointmentObserver.java   # Observer interface
                │   ├── AppointmentSubject.java    # Subject base class
                │   ├── ConsoleNotificationObserver.java
                │   └── EmailNotificationObserver.java
                ├── service/
                │   ├── DoctorService.java         # Doctor CRUD & stream queries
                │   ├── PatientService.java        # Patient CRUD & overloaded search
                │   └── AppointmentService.java    # Scheduling, billing & observers
                ├── strategy/
                │   ├── BillingStrategy.java       # Strategy interface
                │   ├── StandardBillingStrategy.java
                │   ├── InsuranceBillingStrategy.java
                │   ├── SeniorDiscountBillingStrategy.java
                │   └── BillFactory.java           # Factory pattern implementation
                ├── test/
                │   └── TestRunner.java            # Comprehensive manual test suite
                └── util/
                    ├── Validator.java             # Centralized validation rules
                    ├── DateUtil.java              # Date-time formatting & parsing
                    ├── CSVUtil.java               # File I/O CSV persistence
                    ├── SerializationUtil.java     # Binary object state serialization
                    ├── IdGenerator.java           # Double-Checked Locking Singleton
                    ├── DataStore.java             # Generic DataStore<T> container
                    └── AIHelper.java              # Symptom recommendation engine
```

---

## 🚀 Quick Start & Execution Commands

### 1. Compile the Project
```bash
mvn clean compile
```

### 2. Run Main Application (Standard Interactive Console)
```bash
java -cp target/classes com.airtribe.meditrack.Main
```

### 3. Run Application with `--loadData` Flag (Auto-imports CSV data)
```bash
java -cp target/classes com.airtribe.meditrack.Main --loadData
```

### 4. Run Complete Manual Test Suite (`TestRunner`)
```bash
java -cp target/classes com.airtribe.meditrack.test.TestRunner
```

### 5. Generate HTML JavaDoc Documentation
```bash
mvn javadoc:javadoc
```

---

## 💻 Sample Console Output Preview

```
========================================================================
 WELCOME TO MediTrack Clinic & Appointment Management System (v1.0.0)
 Powered by Core Java, SOLID Design Patterns & Modular Architecture
========================================================================

[SYSTEM INFO] Initializing default seed data...
 [DOCTOR REGISTERED] Dr. Sarah Jenkins [DOC-101] | Spec: Cardiology | Fee: $1200.00 | Exp: 16 yrs | Status: Available
 [PATIENT REGISTERED] Patient Alice Smith [PAT-101] | Age: 29 | Blood Group: A+ | Emergency: No | History Records: 1
 🔔 [ALERT OBSERVER] Appointment #APT-1001 (Alice Smith w/ Dr. Sarah Jenkins) changed from [null] -> [Pending Confirmation]
 📧 [SIMULATED EMAIL SENT] To: alice.smith@example.com | Subject: Appointment Pending Confirmation | Body: Dear Alice Smith, your appointment with Dr. Sarah Jenkins is now Pending Confirmation.

========================================================================
                         MAIN NAVIGATION MENU                           
========================================================================
 1. Doctor Management (Register, List, Search, Specialization Filter)
 2. Patient Management (Register, List, Overloaded Search, Deep Copy)
 3. Appointment Management (Schedule, View, Update Status, Cancel)
 4. Billing & Financials (Payable, Factory, Strategy Patterns)
 5. AI Symptom Checker & Smart Doctor Recommendation Engine
 6. Java 8 Streams Analytics & Clinic Reports
 7. File I/O Data Persistence (CSV & Binary Serialization)
 8. Run Full Manual Unit & Integration Test Suite
 9. Exit Application
========================================================================
Select Menu Option (1-9): 
```

---

## 🧪 Comprehensive Test Suite Summary (`TestRunner`)

Run `TestRunner` to execute automated assertions covering:
1. Encapsulation & Validation invariants (`InvalidDataException`)
2. Inheritance, Upcasting & Dynamic Dispatch (`getSummary()`)
3. Deep vs Shallow Copy cloning (`Patient.clone()` reference independence)
4. Immutability of `BillSummary` (defensive copy verification)
5. Generic `DataStore<T>` storage and retrieval
6. Factory & Strategy billing calculations (`Standard`, `Insurance`, `Senior`)
7. Observer Pattern real-time event notifications
8. Java 8 Streams filtering & average consultation fee calculation
9. AI Engine symptom mapping and appointment slot suggestions
10. CSV file export/import and binary serialization (`.ser`)



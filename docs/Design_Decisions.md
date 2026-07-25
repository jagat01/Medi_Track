# MediTrack Architectural Design & System Decisions

## Executive Overview
This document outlines the architectural patterns, design principles, object-oriented paradigms, and performance decisions implemented in the **MediTrack Clinic & Appointment Management System**.

---

## 1. Core Object-Oriented Programming (OOP) Architecture

```
                       +-------------------+
                       |   MedicalEntity   |  (Abstract Base Class)
                       +---------+---------+
                                 |
                        +--------+--------+
                        |      Person     |  (Abstract Human Entity)
                        +----+-------+----+
                             |       |
              +--------------+       +--------------+
              |                                     |
      +-------v-------+                     +-------v-------+
      |    Doctor     |                     |    Patient    | (Implements Cloneable)
      +---------------+                     +---------------+
```

### 1.1 Encapsulation
- **Implementation**: Private fields in all domain entities (`Doctor`, `Patient`, `Appointment`, `Bill`) with accessor and mutator methods.
- **Centralized Invariant Enforcement**: Mutator methods route validation through `Validator.java` before assigning values (e.g., verifying positive fees, non-empty names, valid phone numbers, and email patterns).

### 1.2 Inheritance & Constructor Chaining
- **Hierarchy**: `MedicalEntity` -> `Person` -> `Doctor` / `Patient`.
- **Constructor Chaining**: Subclass constructors invoke `super(...)` and delegating constructors using `this(...)` to guarantee proper base class initialization.

### 1.3 Polymorphism (Overloading vs Overriding)
- **Method Overloading**: Demonstrated in `PatientService.searchPatient()`:
  - `searchPatient(String patientId)`: Exact ID lookup.
  - `searchPatient(String name, boolean exactMatch)`: Search by patient name.
  - `searchPatient(int minAge, int maxAge)`: Search by age range.
- **Method Overriding & Dynamic Dispatch**:
  - `getSummary()`: Overridden across `MedicalEntity`, `Person`, `Doctor`, `Patient`, `Appointment`, and `Bill`.
  - `calculateTotalAmount()`: Defined in `Payable` interface and implemented in `Bill`.

### 1.4 Abstraction & Interfaces
- **Abstract Classes**: `MedicalEntity` (declares `getSummary()` and `validate()`) and `Person`.
- **Interfaces**:
  - `Payable`: Encapsulates billing payment capabilities and provides a Java 8 `default String printReceipt()` method.
  - `Searchable<T>`: Generic search contract with a default stream-based filter method `searchByKeyword(...)`.

---

## 2. Advanced OOP Features

### 2.1 Deep Copy vs Shallow Copy (Cloning)
- **Problem**: Shallow cloning (`super.clone()`) copies object field references, meaning mutating a cloned object's nested collection modifies the original object's state.
- **Solution**: `Patient` and `Appointment` implement `Cloneable` with **Deep Copy** semantics:
  - `Patient.clone()` instantiates a fresh `ArrayList<>(this.medicalHistory)`.
  - `Appointment.clone()` invokes `patient.clone()` and creates a deep copy of nested `Doctor` and `LocalDateTime` instances.

### 2.2 Immutability Pattern (`BillSummary`)
- `BillSummary` is enforced as immutable:
  - Class declared `final`.
  - All fields are `private final`.
  - No setter methods exist.
  - Returns **defensive copies** of mutable fields (e.g., `LocalDateTime.from(paymentDate)`).

### 2.3 Enums & Type Safety
- Enums replaced magic strings:
  - `Specialization`: Defines medical domains, consultation fee multipliers, and descriptions.
  - `AppointmentStatus`: Defines appointment lifecycle (`PENDING`, `CONFIRMED`, `COMPLETED`, `CANCELLED`) with state helper methods like `canBeCancelled()`.
  - `BillingType`: Defines billing strategies (`STANDARD`, `INSURANCE`, `SENIOR_CITIZEN`).

---

## 3. Software Design Patterns

### 3.1 Singleton Pattern (`IdGenerator`)
- Implements **Double-Checked Locking** with `volatile` instance referencing for thread safety and lazy initialization.
- Uses lock-free `AtomicInteger` counters (`doctorCounter`, `patientCounter`, `appointmentCounter`, `billCounter`) for concurrent ID generation.

### 3.2 Factory Pattern (`BillFactory`)
- Encapsulates bill creation complexity and resolves the corresponding `BillingStrategy` based on the specified `BillingType`.

### 3.3 Strategy Pattern (`BillingStrategy`)
- Enables dynamic switching of billing algorithms at runtime:
  - `StandardBillingStrategy`: Full amount + 18% tax.
  - `InsuranceBillingStrategy`: 30% discount applied before tax.
  - `SeniorDiscountBillingStrategy`: 20% discount applied before tax.

### 3.4 Observer Pattern (`AppointmentSubject` & `AppointmentObserver`)
- Decouples appointment management from notification mechanisms.
- `AppointmentService` inherits from `AppointmentSubject`. When an appointment changes state, registered observers (`ConsoleNotificationObserver`, `EmailNotificationObserver`) automatically receive real-time alerts.

---

## 4. Java 8 Streams, Lambdas & AI Feature

### 4.1 Functional Programming & Streams
- Used extensively in `DoctorService`, `AppointmentService`, and `DataStore` for filtering by specialization, calculating average consultation fees, grouping appointments by doctor, and summing total settled revenue.

### 4.2 AI Helper (`AIHelper`)
- A rule-based expert engine mapping symptom text to medical specializations.
- Recommends available doctors ranked by specialization match and experience years using stream comparators.
- Auto-suggests upcoming appointment time slots.

---

## 5. Persistence Strategy

- **CSV Persistence (`CSVUtil`)**: Reads and writes data to structured CSV files using `try-with-resources`, `BufferedReader`, `BufferedWriter`, and `String.split(",")`.
- **Binary Serialization (`SerializationUtil`)**: Uses native Java `ObjectOutputStream` / `ObjectInputStream` to snapshot full application state to `.ser` binary files.

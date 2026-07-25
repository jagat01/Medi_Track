# MediTrack Environment Setup & Execution Guide

## Overview
This document provides step-by-step instructions to configure the Java Development Kit (JDK), set up environment variables, build the project using Apache Maven, run the interactive CLI application, execute unit tests, and generate JavaDoc documentation.

---

## 1. Prerequisites & Environment Setup

### 1.1 Download and Install JDK
MediTrack requires **JDK 17 or higher** (JDK 17, 21, or 26 recommended).

1. Download OpenJDK or Oracle JDK from [Oracle JDK Downloads](https://www.oracle.com/java/technologies/downloads/) or [Eclipse Adoptium (Temurin)](https://adoptium.net/).
2. Run the installer and select your preferred installation directory.

### 1.2 Configure Environment Variables (Windows)
1. Open **System Properties** -> **Environment Variables**.
2. Under **System Variables**, click **New**:
   - **Variable Name**: `JAVA_HOME`
   - **Variable Value**: `C:\Program Files\Java\jdk-17` (or your JDK installation path).
3. Find the `Path` variable in System Variables, click **Edit**, and add:
   - `%JAVA_HOME%\bin`
4. Verify installation in Terminal or PowerShell:
   ```powershell
   java -version
   javac -version
   ```

---

## 2. Project Directory Structure

```
Medi_Track/
├── pom.xml                        # Maven Build File
├── README.md                      # Comprehensive Project Documentation
├── docs/                          # Architecture & Setup Documentation
│   ├── JVM_Report.md
│   ├── Setup_Instructions.md
│   └── Design_Decisions.md
├── src/
│   ├── main/java/com/airtribe/meditrack/
│   │   ├── Main.java              # Entry point & Interactive Console UI
│   │   ├── constants/             # Application constants & static blocks
│   │   ├── entity/                # Domain models (MedicalEntity, Person, Doctor, Patient, Bill, BillSummary)
│   │   ├── enums/                 # Enums (Specialization, AppointmentStatus, BillingType)
│   │   ├── exception/             # Custom runtime & checked exceptions
│   │   ├── interfaces/            # Searchable & Payable contracts
│   │   ├── observer/              # Observer Pattern for notifications
│   │   ├── service/               # DoctorService, PatientService, AppointmentService
│   │   ├── strategy/              # BillingStrategy & BillFactory
│   │   ├── test/                  # TestRunner manual test suite
│   │   └── util/                  # Validator, CSVUtil, DateUtil, IdGenerator, DataStore, AIHelper
```

---

## 3. Building & Running MediTrack via Command Line (CLI)

### 3.1 Build using Apache Maven
Run the following command from the project root directory:

```bash
mvn clean compile
```

To package the application into an executable JAR file:

```bash
mvn clean package
```

### 3.2 Running the Application

#### Option A: Direct Java Command (Standard Launch with Seed Data)
```bash
java -cp target/classes com.airtribe.meditrack.Main
```

#### Option B: Launch with `--loadData` CLI Flag (Auto-imports CSV data)
```bash
java -cp target/classes com.airtribe.meditrack.Main --loadData
```

#### Option C: Launch with `--test` CLI Flag (Executes Manual Test Suite)
```bash
java -cp target/classes com.airtribe.meditrack.Main --test
```

#### Option D: Execute TestRunner Directly
```bash
java -cp target/classes com.airtribe.meditrack.test.TestRunner
```

---

## 4. Generating JavaDoc Documentation (Bonus)

To generate complete HTML JavaDoc documentation:

```bash
mvn javadoc:javadoc
```

The generated documentation will be located in:
`target/site/apidocs/index.html`

---

## 5. IDE Setup (IntelliJ IDEA / Eclipse / VS Code)

### IntelliJ IDEA
1. Open IntelliJ IDEA -> **File** -> **Open...** -> Select `Medi_Track` directory.
2. IntelliJ will automatically detect `pom.xml` and import Maven dependencies.
3. Verify project SDK under **File** -> **Project Structure** -> **Project SDK** is set to **Java 17+**.
4. Right-click `com.airtribe.meditrack.Main` and select **Run 'Main.main()'**.

### Eclipse
1. Open Eclipse -> **File** -> **Import...** -> **Existing Maven Projects**.
2. Browse to `Medi_Track` folder and finish import.
3. Right-click `Main.java` -> **Run As** -> **Java Application**.

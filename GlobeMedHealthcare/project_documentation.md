# GlobeMed Healthcare Management System Documentation

## Project Overview
GlobeMed Healthcare is a comprehensive management system designed to streamline healthcare operations, including patient data management, appointment scheduling, insurance claims processing, and financial reporting. The system is built with a focus on modularity, scalability, and security, utilizing industry-standard design patterns to ensure robust architecture.

---

## Architectural Design Patterns

### 1. Adapter Pattern
**Purpose**: Integrates external patient data systems that have incompatible interfaces.
- **Classes**: `ExternalPatientSystem`, `PatientDataAdapter`.
- **Functionality**: The `PatientDataAdapter` adapts the data format from `ExternalPatientSystem` into the internal `Patient` model used by GlobeMed.

### 2. Command Pattern
**Purpose**: Encapsulates appointment-related actions as objects, allowing for request queuing and logging.
- **Classes**: `Command` (Interface), `BookAppointmentCommand`, `CancelAppointmentCommand`, `Scheduler`.
- **Functionality**: The `Scheduler` executes commands without knowing the specific details of the action, decoupling the requester from the executor.

### 3. Decorator Pattern
**Purpose**: Dynamically adds security layers (Encryption, Logging) to data storage without altering the core logic.
- **Classes**: `DataSource` (Interface), `BasicDataSource`, `DataSourceDecorator`, `EncryptionDecorator`, `LoggingDecorator`.
- **Functionality**: Wraps the basic data source with layers that encrypt data before writing and log access attempts.

### 4. Chain of Responsibility Pattern
**Purpose**: Directs medical claims through a sequence of validation and approval steps.
- **Classes**: `ClaimHandler` (Abstract), `ValidationHandler`, `InsuranceHandler`, `ApprovalHandler`, `PaymentHandler`.
- **Functionality**: Each handler decides whether to process the claim or pass it to the next handler in the chain.

### 5. Visitor Pattern
**Purpose**: Enables the generation of different types of reports (Financial, Patient) without modifying the model classes.
- **Classes**: `ReportElement`, `ReportVisitor`, `FinancialReportVisitor`, `Treatment`, `BillingRecord`.
- **Functionality**: Elements like `Treatment` and `BillingRecord` "accept" a visitor, which then performs operations based on the element type.

### 6. Strategy Pattern
**Purpose**: Manages user roles and permissions dynamically.
- **Classes**: `User`, `Role`, `DoctorRole`, `NurseRole`, `AdminRole`.
- **Functionality**: The `User` class holds a reference to a `Role` strategy, which defines the specific actions permitted for that role.

### 7. Singleton Pattern
**Purpose**: Ensures a single point of control for application-wide security management.
- **Classes**: `AppSecurityManager`.
- **Functionality**: Provides a global instance to manage access control across the system.

---

## UML Class Diagram

```mermaid
classDiagram
    %% Core Models
    class Patient {
        +String id
        +String name
        +String medicalHistory
    }
    class Appointment {
        +String patientName
        +String doctorName
        +String date
    }
    class Claim {
        +String claimId
        +double amount
    }

    %% Adapter Pattern
    class ExternalPatientSystem {
        +String getExtData()
    }
    class PatientDataAdapter {
        -ExternalPatientSystem externalSystem
        +Patient getPatient()
    }
    PatientDataAdapter ..> Patient : creates
    PatientDataAdapter --> ExternalPatientSystem : uses

    %% Command Pattern
    class Command {
        <<interface>>
        +execute()
    }
    class BookAppointmentCommand {
        -Appointment appt
        +execute()
    }
    class CancelAppointmentCommand {
        -Appointment appt
        +execute()
    }
    class Scheduler {
        +executeCommand(Command cmd)
    }
    BookAppointmentCommand ..|> Command
    CancelAppointmentCommand ..|> Command
    Scheduler --> Command : executes

    %% Chain of Responsibility
    class ClaimHandler {
        <<abstract>>
        -ClaimHandler next
        +setNext(ClaimHandler next)
        +process(Claim claim)
    }
    class ValidationHandler { +process(Claim claim) }
    class InsuranceHandler { +process(Claim claim) }
    class ApprovalHandler { +process(Claim claim) }
    class PaymentHandler { +process(Claim claim) }
    ValidationHandler --|> ClaimHandler
    InsuranceHandler --|> ClaimHandler
    ApprovalHandler --|> ClaimHandler
    PaymentHandler --|> ClaimHandler
    ClaimHandler --> ClaimHandler : next

    %% Strategy Pattern (Roles)
    class Role {
        <<interface>>
        +showPermissions()
    }
    class AdminRole { +showPermissions() }
    class DoctorRole { +showPermissions() }
    class User {
        -Role role
        +setRole(Role role)
        +performAction()
    }
    AdminRole ..|> Role
    DoctorRole ..|> Role
    User --> Role : has

    %% Visitor Pattern
    class ReportVisitor {
        <<interface>>
        +visit(Treatment t)
        +visit(BillingRecord b)
    }
    class FinancialReportVisitor {
        +visit(Treatment t)
        +visit(BillingRecord b)
    }
    class ReportElement {
        <<interface>>
        +accept(ReportVisitor v)
    }
    class Treatment { +accept(ReportVisitor v) }
    class BillingRecord { +accept(ReportVisitor v) }
    FinancialReportVisitor ..|> ReportVisitor
    Treatment ..|> ReportElement
    BillingRecord ..|> ReportElement
    ReportElement ..> ReportVisitor : accepts

    %% Decorator Pattern
    class DataSource {
        <<interface>>
        +writeData(String data)
        +readData() String
    }
    class BasicDataSource { +writeData(String data) }
    class DataSourceDecorator {
        -DataSource wrappee
        +writeData(String data)
    }
    class EncryptionDecorator { +writeData(String data) }
    BasicDataSource ..|> DataSource
    DataSourceDecorator ..|> DataSource
    DataSourceDecorator --> DataSource : wraps
    EncryptionDecorator --|> DataSourceDecorator

    %% Singleton
    class AppSecurityManager {
        -static AppSecurityManager instance
        -AppSecurityManager()
        +static getInstance() AppSecurityManager
    }
```

---

## Working Code Illustration

The following code snippet from `Main.java` demonstrates how these patterns interact to provide a cohesive system experience.

```java
// Combining Security (Decorator) and Singleton
DataSource source = new BasicDataSource();
DataSource secure = new EncryptionDecorator(
                        new LoggingDecorator(source)
                    );

secure.writeData("Patient Confidential Data");
System.out.println("Output: " + secure.readData());

AppSecurityManager manager = AppSecurityManager.getInstance();
manager.showAccess();

// Handling Claims (Chain of Responsibility)
Claim claim = new Claim("C001", 5000);
ClaimHandler chain = new ValidationHandler();
chain.setNext(new InsuranceHandler())
     .setNext(new ApprovalHandler())
     .setNext(new PaymentHandler());

chain.process(claim);

// Dynamic Role Switching (Strategy)
User user = new User(new DoctorRole());
user.performAction(); // Doctor permissions
user.setRole(new AdminRole());
user.performAction(); // Admin permissions
```

---

*Document generated on 2026-04-18*

# Hospital Management System

A Java-based Hospital Management System combining Object-Oriented Programming (OOP) principles with a MySQL database backend. It includes both a Swing desktop GUI and a console-based interface for managing patients, appointments, doctors, staff, hospital rooms, billing, and pharmacy orders.

## Features

- **Patient Portal**: Book appointments, view appointment details, and generate itemized bills (doctor fees + room charges).
- **Doctor Portal**: Passkey-protected view of assigned patients.
- **Staff Portal**: Passkey-protected view of assigned rooms and schedules.
- **Pharmacy**: Browse medicines by category (`Fever`, `Gastric`, `Cough`, `Pain Relief`, `Skin Care`, `Antibiotics`), place orders, and calculate totals.
- **Admin Portal**: Passkey-protected CRUD management for patients, doctors, staff, and medicines, plus pharmacy order history lookup.
- **Room Management**: Tracks availability and pricing for `Regular Room`, `Operation Theatre`, and `ICU` rooms.

## Project Structure

```text
.
├── Code/
│   ├── HospitalManagementSystem.java   # Console/CLI entry point
│   ├── test.java                       # Standalone JDBC connection test
│   ├── GUI/
│   │   ├── HospitalManagementGUI.java  # Main Swing GUI entry point
│   │   ├── PatientAppointmentGUI.java  # Appointment booking dialog/window
│   │   ├── PharmacyGUI.java            # Pharmacy ordering window
│   │   └── AdminManagementGUI.java     # Standalone admin table manager
│   ├── Services/
│   │   ├── Admin.java                  # Console admin CRUD operations
│   │   ├── BillingSystem.java          # Patient billing calculations
│   │   ├── Pharmacy.java               # Console pharmacy ordering service
│   │   ├── RoomSystem.java             # Room availability queries
│   │   └── UserSystem.java             # Appointment & user lookup service
│   ├── Users/
│   │   ├── User.java                   # Abstract base user class
│   │   ├── Patient.java
│   │   ├── Doctor.java
│   │   └── Staff.java
│   └── Rooms/
│       ├── ICU.java
│       ├── OperationTheater.java
│       └── RegularRoom.java
├── lib/
│   └── mysql-connector-j-9.2.0.jar     # MySQL JDBC driver
├── OOP Project.iml                     # IntelliJ IDEA module definition
└── Project Mapping.scap                # Project mapping diagram (Scapple)
```

> **Note:** `Read Me.txt` is retained from an earlier text-file-based prototype. The active codebase in `Code/` uses MySQL via JDBC.

## Prerequisites

- **Java Development Kit (JDK)**: JDK 22 (configured in `.idea/misc.xml`, compatible with recent JDK versions)
- **MySQL Server**: Running locally on port `3306`
- **MySQL Connector/J**: Bundled at `lib/mysql-connector-j-9.2.0.jar`

## Database Setup

The application connects to MySQL using the following default settings in the source files:

- **JDBC URL**: `jdbc:mysql://localhost:3306/Hospitalmanagementsystem`
- **Username**: `root`
- **Password**: `1234`

Ensure a MySQL database named `Hospitalmanagementsystem` exists with the expected tables (`patient`, `doctor`, `staff`, `room`, `medicine`, `orders`, `ordered_item`), or update the `DriverManager.getConnection(...)` credentials across `Code/` to match your local MySQL configuration.

## Running the Project

### Using IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA (it uses `OOP Project.iml` with `Code/` as the source root and `lib/mysql-connector-j-9.2.0.jar` as a dependency).
2. Run **`GUI.HospitalManagementGUI`** for the desktop Swing interface, or **`HospitalManagementSystem`** for the terminal interface.

### Using the Command Line (PowerShell / Windows)

Compile all Java sources to `out/production/OOP Project`:

```powershell
mkdir -Force "out\production\OOP Project"
$sources = Get-ChildItem -Path Code -Filter *.java -Recurse | ForEach-Object { $_.FullName }
javac -cp "lib\mysql-connector-j-9.2.0.jar" -d "out\production\OOP Project" $sources
```

Run the Swing GUI:

```powershell
java -cp "out\production\OOP Project;lib\mysql-connector-j-9.2.0.jar" GUI.HospitalManagementGUI
```

Or run the console interface:

```powershell
java -cp "out\production\OOP Project;lib\mysql-connector-j-9.2.0.jar" HospitalManagementSystem
```

## Default Role Passkeys

Both the GUI and console interfaces prompt for a passkey when entering restricted portals:

| Role   | Default Passkey |
| ------ | --------------- |
| Doctor | `doctor123`     |
| Staff  | `staff123`      |
| Admin  | `admin123`      |

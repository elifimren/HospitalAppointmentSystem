# Hospital Appointment System
A desktop hospital appointment management application built with **Java Swing** and **MySQL**.

## Features
- **Patient registration** — capture ID, name, surname, age, and gender
- **Appointment booking** across 4 departments: Dermatology, Neurology, Cardiology, Eye Clinic
- **Duplicate ID prevention** — checked against the database before saving a new patient
- **Appointment overview screen** — view all registered patients and their appointments
- **Persistent storage with MySQL** — patient and appointment data is saved to a real database instead of only living in memory

## Tech Stack
- Java (Swing, built with Eclipse / Scene Builder-style layout)
- MySQL (via `mysql-connector-j-9.2.0`)
- JDBC for the database layer

## Project Structure
```
HospitalAppointmentSystem/
├── README.md
├── schema.sql              # run this once to create the database and tables
├── lib/
│   └── mysql-connector-j-9.2.0.jar
└── src/
    └── hosp/
        ├── FormPage.java          # patient registration screen (entry point)
        ├── DepartmentPage.java    # appointment booking screen (reused for all 4 departments)
        ├── DepartmentData.java    # static hospital/doctor/date lists
        ├── AppointmentPage.java   # list of all patients & appointments
        ├── Patient.java           # patient model
        └── DatabaseManager.java   # JDBC layer — handles all SQL queries
```

## Setup

### 1. Install MySQL
Make sure a local MySQL server is running (e.g. via XAMPP, MySQL Workbench, or the standalone MySQL server).

### 2. Create the database
Run `schema.sql` (included in this repo) against your MySQL server. This creates the `hospital_db` database along with the `patients` and `appointments` tables.

```bash
mysql -u root -p < schema.sql
```

### 3. Configure your database credentials
Open `src/hosp/DatabaseManager.java` and update the connection constants at the top of the file with **your own** MySQL username and password:

```java
private static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
private static final String USER = "your_mysql_username";
private static final String PASSWORD = "your_mysql_password";
```

### 4. Add the MySQL connector to your build path (Eclipse)
1. Right-click the project → **Build Path** → **Configure Build Path**
2. Go to **Libraries** → **Add JARs**
3. Select `lib/mysql-connector-j-9.2.0.jar`
4. Apply and close

### 5. Run the app
Run `FormPage.java` — it's the main entry point.

## How it works
1. `FormPage` collects patient details and saves them via `DatabaseManager.savePatient()`.
2. Selecting a department opens `DepartmentPage`, where hospital, doctor, and date can be chosen for the most recently added patient.
3. `AppointmentPage` lists all patients and their appointments for review.
4. `DatabaseManager` centralizes all SQL: inserting patients/appointments, checking for duplicate IDs, and loading records back out.

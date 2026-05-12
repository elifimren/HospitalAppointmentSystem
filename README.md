# Hospital Appointment System

A Java Swing desktop application for managing hospital appointments.

## Features

- Register patients with ID, name, surname, age, and gender
- Choose from 4 departments: Dermatology, Neurology, Cardiology, Eye Clinic
- Select hospital, doctor, and appointment date
- View all patients and their appointments in one screen
- Input validation (duplicate ID check, empty field check, gender selection)

## Project Structure

```
src/hosp/
├── FormPage.java        # Main window — patient registration & department selection
├── DepartmentPage.java  # Reusable appointment page (used by all 4 departments)
├── DepartmentData.java  # All hospital, doctor, and date data in one place
├── AppointmentPage.java # View all patients and appointments
└── Patient.java         # Patient model
```

## How to Run

1. Open project in Eclipse (or any Java IDE)
2. Run `FormPage.java`

## Tech Stack

- Java
- Java Swing (GUI)
- ArrayList (in-memory storage)

## Roadmap

- [ ] SQLite database integration
- [ ] Persistent storage across sessions
- [ ] Search / filter appointments
- [ ] Cancel / update appointment
```

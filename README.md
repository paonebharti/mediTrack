# MediTrack – Java Console Application

A simple **Healthcare Management System** built using Core Java.  
This project demonstrates object-oriented design, layered architecture, Java Streams, and clean console-based UI.

---

## Features

### Patient Management
- Add Patient
- View All Patients
- Search Patient by ID or Name
- Update Patient
- Delete Patient

### Doctor Management
- Add Doctor
- View All Doctors
- Search Doctor by:
  - ID
  - Name
  - Specialization (Enum)
- Filter Doctors by Specialization
- Compute Average Consultation Fee

### Appointment Management
- Book Appointment
- View Appointments
- Cancel Appointment
- Slot Validation:
  - No overlapping appointments
  - Slot must be in the future
  - Booking allowed up to **30 days**

### Billing
- Generate Bill for Appointment
- Tax calculation using constants
- Appointment auto-confirmed after bill generation

### Analytics (Java Streams)
- Confirmed appointments count per doctor
- Average doctor consultation fee
- Filter doctors by specialization

---

## Tech Stack

- Java 8+
- OOP (Encapsulation, Abstraction)
- Enums
- Method Overloading
- Criteria Object Pattern
- Java Streams & Lambdas
- Console-based UI

---

## Project Structure

```
com.airtribe.meditrack
│
├── constants
├── entity
├── enums
├── exception
├── service
├── ui
└── util
```

---

## How to Run

### 1. Compile
```
javac -d out src/com/airtribe/meditrack/Main.java
```

### 2. Run
```
java -cp out com.airtribe.meditrack.Main
```

---

## Design Highlights

- **Layered Architecture**: UI → Service → DataStore
- **In-Memory Storage** using generic `DataStore<T>`
- **Enum-based design** for Specialization & Appointment Status
- **Constants** for Tax, Slot Duration, Booking Window
- **Validation-first approach** for business rules

---

## Future Improvements

- File persistence (CSV/Serialization)
- Payment modes
- REST API (Spring Boot)
- Database integration
- Web UI

---

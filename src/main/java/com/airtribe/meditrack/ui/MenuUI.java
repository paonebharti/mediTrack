package com.airtribe.meditrack.ui;

import com.airtribe.meditrack.service.DataPersistenceService;

import java.util.Scanner;

public class MenuUI {

    private final PatientUI patientUI;
    private final DoctorUI doctorUI;
    private final AppointmentUI appointmentUI;
    private final Scanner scanner;
    private final DataPersistenceService persistence;

    public MenuUI(PatientUI patientUI,
                  DoctorUI doctorUI,
                  AppointmentUI appointmentUI,
                  Scanner scanner, DataPersistenceService persistence) {
        this.patientUI = patientUI;
        this.doctorUI = doctorUI;
        this.appointmentUI = appointmentUI;
        this.scanner = scanner;
        this.persistence = persistence;
    }

    public void start() {
        while (true) {
            System.out.println("\n===== MediTrack Main Menu =====");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1: patientUI.showMenu(); break;
                    case 2: doctorUI.showMenu(); break;
                    case 3: appointmentUI.showMenu(); break;
                    case 0: persistence.saveAll();
                        System.out.println("Data saved. Exiting...");
                        return;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
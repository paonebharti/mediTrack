package com.airtribe.meditrack.ui;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.service.PatientService;

import java.util.List;
import java.util.Scanner;

public class PatientUI {

    private final PatientService patientService;
    private final Scanner scanner;

    public PatientUI(PatientService patientService, Scanner scanner) {
        this.patientService = patientService;
        this.scanner = scanner;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Get Patient By ID / Name");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1: addPatient(); break;
                    case 2: viewPatients(); break;
                    case 3: getPatient(); break;
                    case 4: updatePatient(); break;
                    case 5: deletePatient(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addPatient() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        Patient patient = patientService.addPatient(name, phone, age);
        System.out.println("Added: " + patient);
    }

    private void viewPatients() {
        List<Patient> patients = patientService.getAllPatients();
        patients.forEach(System.out::println);
    }

    private void getPatient() {
        System.out.println("\nSearch Patient By:");
        System.out.println("1. ID");
        System.out.println("2. Name");

        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter Patient ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                Patient patient = patientService.getPatient(id);

                if (patient == null) {
                    System.out.println("Patient not found");
                } else {
                    System.out.println(patient);
                }
                break;

            case 2:
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();

                List<Patient> patients = patientService.getPatient(name);

                if (patients.isEmpty()) {
                    System.out.println("No patients found");
                } else {
                    patients.forEach(System.out::println);
                }
                break;

            default:
                System.out.println("Invalid choice");
        }
    }

    private void updatePatient() {
        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New Name: ");
        String name = scanner.nextLine();

        System.out.print("New Phone: ");
        String phone = scanner.nextLine();

        System.out.print("New Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        patientService.updatePatient(id, name, phone, age);
        System.out.println("Patient updated");
    }

    private void deletePatient() {
        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        patientService.deletePatient(id);
        System.out.println("Patient deleted");
    }
}
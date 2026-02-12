package com.airtribe.meditrack.ui;

import com.airtribe.meditrack.criteria.DoctorSearchCriteria;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.service.DoctorService;

import java.util.List;
import java.util.Scanner;

public class DoctorUI {

    private final DoctorService doctorService;
    private final Scanner scanner;

    public DoctorUI(DoctorService doctorService, Scanner scanner) {
        this.doctorService = doctorService;
        this.scanner = scanner;
    }

    public void showMenu() {

        while (true) {
            System.out.println("\n--- Doctor Menu ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Search Doctor");
            System.out.println("4. Delete Doctor");
            System.out.println("5. Search By Specialization");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1: addDoctor(); break;
                    case 2: viewAllDoctors(); break;
                    case 3: searchDoctor(); break;
                    case 4: deleteDoctor(); break;
                    case 5: searchBySpecialization(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addDoctor() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.println("Available Specializations:");
        for (Specialization spec : Specialization.values()) {
            System.out.println("- " + spec);
        }

        System.out.print("Enter Specialization: ");
        String specInput = scanner.nextLine().toUpperCase();
        Specialization specialization = Specialization.valueOf(specInput);

        System.out.print("Consultation Fee: ");
        double fee = scanner.nextDouble();
        scanner.nextLine();

        Doctor doctor = doctorService.addDoctor(name, phone, specialization, fee);
        System.out.println("Added: " + doctor);
    }

    private void viewAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        doctors.forEach(System.out::println);
    }

    private void deleteDoctor() {
        System.out.print("Enter Doctor ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        doctorService.deleteDoctor(id);
        System.out.println("Doctor deleted successfully");
    }

    private void searchDoctor() {

        DoctorSearchCriteria criteria = new DoctorSearchCriteria();

        System.out.println("\nSearch By:");
        System.out.println("1. ID");
        System.out.println("2. Name");
        System.out.println("3. Specialization");
        System.out.println("4. Multiple Filters");

        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter Doctor ID: ");
                criteria.setId(scanner.nextInt());
                scanner.nextLine();
                break;

            case 2:
                System.out.print("Enter Name: ");
                criteria.setName(scanner.nextLine());
                break;

            case 3:
                System.out.println("Available Specializations:");
                for (Specialization spec : Specialization.values()) {
                    System.out.println("- " + spec);
                }

                System.out.print("Enter Specialization: ");
                String specInput = scanner.nextLine().toUpperCase();
                criteria.setSpecialization(Specialization.valueOf(specInput));
                break;

            case 4:
                System.out.print("Enter ID (or press Enter to skip): ");
                String idInput = scanner.nextLine();
                if (!idInput.isEmpty()) {
                    criteria.setId(Integer.parseInt(idInput));
                }

                System.out.print("Enter Name (or press Enter to skip): ");
                String nameInput = scanner.nextLine();
                if (!nameInput.isEmpty()) {
                    criteria.setName(nameInput);
                }

                System.out.println("Available Specializations:");
                for (Specialization spec : Specialization.values()) {
                    System.out.println("- " + spec);
                }

                System.out.print("Enter Specialization (or press Enter to skip): ");
                String specInputMulti = scanner.nextLine();
                if (!specInputMulti.isEmpty()) {
                    criteria.setSpecialization(
                            Specialization.valueOf(specInputMulti.toUpperCase())
                    );
                }
                break;

            default:
                System.out.println("Invalid choice");
                return;
        }

        List<Doctor> results = doctorService.searchDoctor(criteria);

        if (results.isEmpty()) {
            System.out.println("No doctors found");
        } else {
            results.forEach(System.out::println);
        }
    }

    public void searchBySpecialization() {
        try {
            System.out.println("\nAvailable Specializations:");
            for (Specialization s : Specialization.values()) {
                System.out.println("- " + s);
            }

            System.out.print("Enter specialization: ");
            String input = scanner.nextLine().toUpperCase();

            Specialization specialization = Specialization.valueOf(input);

            List<Doctor> doctors = doctorService.getDoctorsBySpecialization(specialization);

            if (doctors.isEmpty()) {
                System.out.println("No doctors found for this specialization.");
            } else {
                doctors.forEach(System.out::println);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid specialization.");
        }
    }
}
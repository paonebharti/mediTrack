package com.airtribe.meditrack.ui;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.BillingService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AppointmentUI {

    private final AppointmentService appointmentService;
    private final BillingService billingService;
    private final Scanner scanner;

    public AppointmentUI(AppointmentService appointmentService, BillingService billingService, Scanner scanner) {
        this.appointmentService = appointmentService;
        this.billingService = billingService;
        this.scanner = scanner;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Appointment Menu ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Get Appointment By ID");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. Generate Bill");
            System.out.println("6. View Analytics");
            System.out.println("7. Average Consultation Fee");
            System.out.println("0. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1: bookAppointment(); break;
                    case 2: viewAppointments(); break;
                    case 3: getAppointmentById(); break;
                    case 4: cancelAppointment(); break;
                    case 5: generateBill(); break;
                    case 6: getAnalytics(); break;
                    case 7: showAverageFee(); break;
                    case 0: return;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void bookAppointment() {
        System.out.print("Patient ID: ");
        int patientId = scanner.nextInt();

        System.out.print("Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter date-time (yyyy-MM-ddTHH:mm): ");
        String input = scanner.nextLine();

        LocalDateTime dateTime = LocalDateTime.parse(input);

        Appointment appointment = appointmentService.bookAppointment(patientId, doctorId, dateTime, AppointmentStatus.PENDING);

        System.out.println("Booked: " + appointment);
    }

    private void viewAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        appointments.forEach(System.out::println);
    }

    private void getAppointmentById() {
        System.out.print("Enter Appointment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Appointment appointment = appointmentService.getAppointmentById(id);
        System.out.println(appointment);
    }

    private void cancelAppointment() {
        System.out.print("Enter Appointment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        appointmentService.updateStatus(id, AppointmentStatus.CANCELLED);
        System.out.println("Appointment cancelled");
    }

    private void generateBill() {
        System.out.print("Enter Appointment ID: ");
        int billId = scanner.nextInt();
        scanner.nextLine();

        System.out.print(billingService.generateBill(billId));
    }

    private void getAnalytics() {
        Map<Integer, Long> analytics = appointmentService.getConfirmedAppointmentsCountByDoctor();

        System.out.println("\n--- Confirmed Appointments per Doctor ---");

        if (analytics.isEmpty()) {
            System.out.println("No confirmed appointments found.");
            return;
        }

        analytics.forEach((doctorId, count) ->
                System.out.println("Doctor ID: " + doctorId +
                        " | Confirmed Appointments: " + count)
        );
    }

    public void showAverageFee() {
        double avg = appointmentService.getAverageConfirmedConsultationFee();
        System.out.println("\nAverage Consultation Fee (Confirmed): " + avg);
    }
}
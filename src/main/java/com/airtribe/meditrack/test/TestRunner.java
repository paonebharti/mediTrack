package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.service.*;

import java.time.LocalDateTime;

public class TestRunner {

    private static PatientService patientService;
    private static DoctorService doctorService;
    private static AppointmentService appointmentService;
    private static BillingService billingService;

    public static void main(String[] args) {

        System.out.println("===== MediTrack Manual Tests =====");

        // Initialize services
        patientService = new PatientService();
        doctorService = new DoctorService();
        appointmentService = new AppointmentService(patientService, doctorService);
        billingService = new BillingService(appointmentService, patientService, doctorService);

        testPatientCreation();
        testDoctorCreation();
        testAppointmentBooking();
        testSlotConflict();
        testBillingConfirmation();

        System.out.println("===== Tests Completed =====");
    }

    // -------------------------------------------------
    // Helper Methods
    // -------------------------------------------------

    private static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName);
        }
    }

    private static void expectException(Runnable action) {
        try {
            action.run();
            System.out.println("FAIL: " + "Slot Conflict Check");
        } catch (Exception e) {
            System.out.println("PASS: " + "Slot Conflict Check");
        }
    }

    // -------------------------------------------------
    // Tests
    // -------------------------------------------------

    private static void testPatientCreation() {
        Patient p = patientService.addPatient("Vayu", "9999999999", 25);
        assertTrue(p != null && p.getName().equals("Vayu"), "Create Patient");
    }

    private static void testDoctorCreation() {
        Doctor d = doctorService.addDoctor(
                "Dr. Sharma",
                "8888888888",
                Specialization.CARDIOLOGIST,
                500
        );

        assertTrue(d != null && d.getSpecialization() == Specialization.CARDIOLOGIST,
                "Create Doctor");
    }

    private static void testAppointmentBooking() {

        Patient p = patientService.addPatient("Test Patient", "7777777777", 30);
        Doctor d = doctorService.addDoctor(
                "Dr. Test",
                "6666666666",
                Specialization.GENERAL_PHYSICIAN,
                400
        );

        LocalDateTime slot = LocalDateTime.now().plusDays(1);

        Appointment a = appointmentService.bookAppointment(p.getId(), d.getId(), slot, AppointmentStatus.PENDING);

        assertTrue(a != null && a.getDoctorId() == d.getId(),
                "Book Appointment");
    }

    private static void testSlotConflict() {

        Patient p = patientService.addPatient("Conflict Patient", "5555555555", 40);
        Doctor d = doctorService.addDoctor(
                "Dr. Conflict",
                "4444444444",
                Specialization.DERMATOLOGIST,
                300
        );

        LocalDateTime slot = LocalDateTime.now().plusDays(2);

        appointmentService.bookAppointment(p.getId(), d.getId(), slot, AppointmentStatus.PENDING);

        expectException(() ->
                        appointmentService.bookAppointment(p.getId(), d.getId(), slot, AppointmentStatus.PENDING)
        );
    }

    private static void testBillingConfirmation() {

        Patient p = patientService.addPatient("Billing Patient", "3333333333", 28);
        Doctor d = doctorService.addDoctor(
                "Dr. Billing",
                "2222222222",
                Specialization.NEUROLOGIST,
                800
        );

        LocalDateTime slot = LocalDateTime.now().plusDays(3);

        Appointment a = appointmentService.bookAppointment(
                p.getId(),
                d.getId(),
                slot,
                AppointmentStatus.PENDING
        );

        billingService.generateBill(a.getId());

        Appointment updated = appointmentService.getAppointmentById(a.getId());

        assertTrue(updated.getStatus().name().equals("CONFIRMED"),
                "Billing Confirms Appointment");
    }
}

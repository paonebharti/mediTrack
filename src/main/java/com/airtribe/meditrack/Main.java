package com.airtribe.meditrack;

import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.ui.*;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean loadData = Arrays.stream(args).anyMatch("--loadData"::equalsIgnoreCase);

        // Services
        PatientService patientService = new PatientService();
        DoctorService doctorService = new DoctorService();
        AppointmentService appointmentService = new AppointmentService(patientService, doctorService);
        BillingService billingService = new BillingService(appointmentService, patientService, doctorService);
        DataPersistenceService dataPersistenceService = new DataPersistenceService(patientService, doctorService, appointmentService);

        // Load conditionally
        if (loadData) {
            System.out.println("Loading persisted data...");
            dataPersistenceService.loadAll();
        } else {
            System.out.println("Starting with fresh data");
        }

        // UI layers
        PatientUI patientUI = new PatientUI(patientService, scanner);
        DoctorUI doctorUI = new DoctorUI(doctorService, scanner);
        AppointmentUI appointmentUI = new AppointmentUI(appointmentService, billingService, scanner);

        // Only redirection
        MenuUI menuUI = new MenuUI(patientUI, doctorUI, appointmentUI, scanner, dataPersistenceService);

        menuUI.start();
    }
}
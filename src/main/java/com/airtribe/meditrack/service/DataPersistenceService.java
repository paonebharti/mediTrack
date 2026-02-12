package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.enums.*;
import com.airtribe.meditrack.util.CSVUtil;

import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DataPersistenceService {

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;

    public DataPersistenceService(PatientService ps,
                                  DoctorService ds,
                                  AppointmentService as) {
        this.patientService = ps;
        this.doctorService = ds;
        this.appointmentService = as;
    }

    public void saveAll() {
        ensureDataFolderExists();
        savePatients();
        saveDoctors();
        saveAppointments();
        System.out.println("Data saved successfully.");
    }

    private void savePatients() {
        List<String> lines = new ArrayList<>();

        for (Patient p : patientService.getAllPatients()) {
            lines.add(p.getId() + "," +
                    p.getName() + "," +
                    p.getPhone() + "," +
                    p.getAge());
        }

        CSVUtil.writeLines(Constants.PATIENT_FILE, lines);
    }

    private void saveDoctors() {
        List<String> lines = new ArrayList<>();

        for (Doctor d : doctorService.getAllDoctors()) {
            lines.add(d.getId() + "," +
                    d.getName() + "," +
                    d.getPhone() + "," +
                    d.getSpecialization() + "," +
                    d.getConsultationFee());
        }

        CSVUtil.writeLines(Constants.DOCTOR_FILE, lines);
    }

    private void saveAppointments() {
        List<String> lines = new ArrayList<>();

        for (Appointment a : appointmentService.getAllAppointments()) {
            lines.add(a.getId() + "," +
                    a.getPatientId() + "," +
                    a.getDoctorId() + "," +
                    a.getDateTime() + "," +
                    a.getStatus());
        }

        CSVUtil.writeLines(Constants.APPOINTMENT_FILE, lines);
    }

    public void loadIfExists() {
        ensureDataFolderExists();

        File p = new File(Constants.PATIENT_FILE);
        File d = new File(Constants.DOCTOR_FILE);
        File a = new File(Constants.APPOINTMENT_FILE);

        if (p.exists() || d.exists() || a.exists()) {
            loadAll();
            System.out.println("Existing data loaded.");
        } else {
            System.out.println("No saved data found. Starting fresh.");
        }
    }

    public void loadAll() {
        ensureDataFolderExists();
        loadPatients();
        loadDoctors();
        loadAppointments();
        System.out.println("Data loaded successfully.");
    }

    private void loadPatients() {
        List<String[]> data = CSVUtil.readLines(Constants.PATIENT_FILE);

        for (String[] row : data) {
            String name = row[1];
            String phone = row[2];
            int age = Integer.parseInt(row[3]);

            patientService.addPatient(name, phone, age);
        }
    }

    private void loadDoctors() {
        List<String[]> data = CSVUtil.readLines(Constants.DOCTOR_FILE);

        for (String[] row : data) {
            String name = row[1];
            String phone = row[2];
            Specialization spec = Specialization.valueOf(row[3]);
            double fee = Double.parseDouble(row[4]);

            doctorService.addDoctor(name, phone, spec, fee);
        }
    }

    private void loadAppointments() {
        List<String[]> data = CSVUtil.readLines(Constants.APPOINTMENT_FILE);

        for (String[] row : data) {
            int patientId = Integer.parseInt(row[1]);
            int doctorId = Integer.parseInt(row[2]);
            LocalDateTime dateTime = LocalDateTime.parse(row[3]);
            AppointmentStatus status = AppointmentStatus.valueOf(row[4]);

            appointmentService.bookAppointment(patientId, doctorId, dateTime, status);
        }
    }

    private void ensureDataFolderExists() {
        File folder = new File(Constants.DATA_FOLDER);

        if (!folder.exists()) {
            boolean created = folder.mkdir();

            if (!created) {
                throw new RuntimeException("Failed to create data directory: " + Constants.DATA_FOLDER);
            }
        }
    }
}

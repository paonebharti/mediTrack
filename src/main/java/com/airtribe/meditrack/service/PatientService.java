package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;

import java.util.List;
import java.util.stream.Collectors;

public class PatientService {

    private final DataStore<Patient> patientStore = new DataStore<>();

    public Patient addPatient(String name, String phone, int age) {

        Validator.validateName(name);
        Validator.validatePhone(phone);
        Validator.validateAge(age);

        int id = IdGenerator.generatePatientId();

        Patient patient = new Patient(id, name, phone, age);

        patientStore.save(id, patient);

        return patient;
    }

    public void updatePatient(int id, String name, String phone, int age) {
        Patient patient = patientStore.findById(id);
        if (patient == null) {
            throw new IllegalArgumentException("Patient not found");
        }

        Validator.validateName(name);
        Validator.validatePhone(phone);
        Validator.validateAge(age);

        patient.setName(name);
        patient.setPhone(phone);
        patient.setAge(age);

    }

    public void deletePatient(int id){
        Patient patient = patientStore.findById(id);
        if (patient == null) {
            throw new IllegalArgumentException("Patient not found");
        }

        patientStore.delete(id);
    }

    public Patient getPatient(int id) {
        Patient patient = patientStore.findById(id);
        if (patient == null) {
            throw new IllegalArgumentException("Patient not found");
        }
        return patient;
    }

    public List<Patient> getPatient(String name) {
        return patientStore.findAll()
                .stream()
                .filter(p -> p.getName()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Patient> getAllPatients() {
        return patientStore.findAll();
    }
}
package com.airtribe.meditrack.service;

import com.airtribe.meditrack.criteria.DoctorSearchCriteria;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.enums.Specialization;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import com.airtribe.meditrack.util.Validator;
import java.util.List;
import java.util.stream.Collectors;

public class DoctorService {

    private final DataStore<Doctor> doctorStore = new DataStore<>();

    public Doctor addDoctor(String name, String phone, Specialization specialization, double fee) {

        Validator.validateName(name);
        Validator.validatePhone(phone);
        Validator.validateFee(fee);

        if (specialization == null) {
            throw new IllegalArgumentException("Specialization cannot be empty");
        }

        int id = IdGenerator.generateDoctorId();

        Doctor doctor = new Doctor(id, name, phone, specialization, fee);

        doctorStore.save(id, doctor);

        return doctor;
    }

    public void updateDoctor(int id, String name, String phone, Specialization specialization, double fees) {
        Doctor doctor = doctorStore.findById(id);
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor not found");
        }

        Validator.validateName(name);
        Validator.validatePhone(phone);
        Validator.validateFee(fees);

        doctor.setName(name);
        doctor.setPhone(phone);
        doctor.setSpecialization(specialization);
        doctor.setConsultationFee(fees);
    }

    public void deleteDoctor(int id){
        Doctor doctor = doctorStore.findById(id);
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor not found");
        }

        doctorStore.delete(id);
    }

    public Doctor getDoctorById(int id) {
        Doctor doctor = doctorStore.findById(id);
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor not found");
        }

        return doctor;
    }

    public List<Doctor> searchDoctor(DoctorSearchCriteria criteria) {

        return doctorStore.findAll()
                .stream()
                .filter(doctor -> {

                    // Filter by ID
                    if (criteria.getId() != null &&
                            doctor.getId() != criteria.getId()) {
                        return false;
                    }

                    // Filter by name (contains, ignore case)
                    if (criteria.getName() != null &&
                            !doctor.getName()
                                    .toLowerCase()
                                    .contains(criteria.getName().toLowerCase())) {
                        return false;
                    }

                    // Filter by specialization
                    if (criteria.getSpecialization() != null &&
                            doctor.getSpecialization() != criteria.getSpecialization()) {
                        return false;
                    }

                    return true;
                })
                .collect(Collectors.toList());
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.findAll();
    }

    public List<Doctor> getDoctorsBySpecialization(Specialization specialization) {
        return doctorStore.findAll()
                .stream()
                .filter(d -> d.getSpecialization() == specialization)
                .toList();
    }
}
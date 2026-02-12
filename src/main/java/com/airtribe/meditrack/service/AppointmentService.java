package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Person;
import com.airtribe.meditrack.exception.ValidationException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.util.IdGenerator;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AppointmentService {

    private final DataStore<Appointment> appointmentStore = new DataStore<>();

    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentService(PatientService patientService, DoctorService doctorService) {
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    public Appointment bookAppointment(int patientId, int doctorId, LocalDateTime startTime, AppointmentStatus status) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime maxAllowed = now.plusDays(Constants.MAX_BOOKING_DAYS);

        if (startTime.isBefore(now) || startTime.isAfter(maxAllowed)) {
            throw new ValidationException("Please enter valid time slot");
        }

        if (patientService.getPatient(patientId) == null) {
            throw new IllegalArgumentException("Patient not found");
        }

        if (doctorService.getDoctorById(doctorId) == null) {
            throw new IllegalArgumentException("Doctor not found");
        }

        LocalDateTime newEndTime = startTime.plusMinutes(Constants.SLOT_DURATION_MINUTES);

        List<Appointment> doctorAppointments = appointmentStore.findAll()
                .stream()
                .filter(a -> a.getDoctorId() == doctorId)
                .filter(a -> a.getStatus() != AppointmentStatus.CANCELLED)
                .toList();

        for (Appointment existing : doctorAppointments) {

            LocalDateTime existingStart = existing.getDateTime();
            LocalDateTime existingEnd = existingStart.plusMinutes(Constants.SLOT_DURATION_MINUTES);

            boolean isOverlap = startTime.isBefore(existingEnd) && newEndTime.isAfter(existingStart);

            if (isOverlap) {
                throw new ValidationException("Slot not available for this doctor");
            }
        }

        int id = IdGenerator.generateAppointmentId();

        Appointment appointment = new Appointment(id, patientId, doctorId, startTime, status);

        appointmentStore.save(id, appointment);

        return appointment;
    }

    public Appointment getAppointmentById(int id) {
        return appointmentStore.findById(id);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.findAll();
    }

    public void updateStatus(int appointmentId, AppointmentStatus status) {
        Appointment appointment = appointmentStore.findById(appointmentId);

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment not found");
        }

        appointment.setStatus(status);
    }

    public Map<Integer, Long> getConfirmedAppointmentsCountByDoctor() {

        List<Appointment> appointments = appointmentStore.findAll();

        return appointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.CONFIRMED)
                .collect(Collectors.groupingBy(
                        Appointment::getDoctorId,
                        Collectors.counting()
                ));
    }

    public double getAverageConfirmedConsultationFee() {

        Map<Integer, Double> doctorFeeMap = doctorService.getAllDoctors()
                .stream()
                .collect(Collectors.toMap(
                        Person::getId,
                        Doctor::getConsultationFee
                ));

        return appointmentStore.findAll()
                .stream()
                .filter(a -> a.getStatus() == AppointmentStatus.CONFIRMED)
                .mapToDouble(a -> doctorFeeMap.getOrDefault(a.getDoctorId(), 0.0))
                .average()
                .orElse(0.0);
    }
}
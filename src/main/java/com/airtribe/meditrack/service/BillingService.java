package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.enums.AppointmentStatus;
import com.airtribe.meditrack.exception.NotFoundException;
import com.airtribe.meditrack.exception.ValidationException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

public class BillingService {

    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    private final DataStore<Bill> billStore = new DataStore<>();

    public BillingService(AppointmentService appointmentService,
                          PatientService patientService,
                          DoctorService doctorService) {
        this.appointmentService = appointmentService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    public String generateBill(int appointmentId) {

        Appointment appointment = appointmentService.getAppointmentById(appointmentId);
        if (appointment == null) {
            throw new NotFoundException("Appointment not found");
        }

        if (appointment.getStatus() == AppointmentStatus.CONFIRMED) {
            throw new ValidationException("Bill has already been generated");
        }

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new ValidationException("Appointment cancelled can not generate bill");
        }

        Patient patient = patientService.getPatient(appointment.getPatientId());
        if (patient == null) {
            throw new NotFoundException("Patient not found");
        }

        Doctor doctor = doctorService.getDoctorById(appointment.getDoctorId());
        if (doctor == null) {
            throw new NotFoundException("Doctor not found");
        }

        double fee = doctor.getConsultationFee();
        double tax = fee * Constants.TAX_RATES;

        BillSummary billSummary = new BillSummary(
                appointmentId,
                patient.getName(),
                doctor.getName(),
                fee,
                tax
        );
        int billId = IdGenerator.generateBillId();
        Bill bill = new Bill(billId, appointmentId, billSummary.getTotalAmount());
        billStore.save(billId, bill);

        appointmentService.updateStatus(appointmentId, AppointmentStatus.CONFIRMED);

        return billSummary.toString();
    }
}
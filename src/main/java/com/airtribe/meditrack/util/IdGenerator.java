package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final AtomicInteger patientIdCounter;
    private static final AtomicInteger doctorIdCounter;
    private static final AtomicInteger appointmentIdCounter;
    private static final AtomicInteger billIdCounter;

    // Static block – runs once when class loads
    static {
        patientIdCounter = new AtomicInteger(1000);
        doctorIdCounter = new AtomicInteger(2000);
        appointmentIdCounter = new AtomicInteger(3000);
        billIdCounter = new AtomicInteger(4000);

        System.out.println("IdGenerator initialized...");
    }

    public static int generatePatientId() {
        return patientIdCounter.incrementAndGet();
    }

    public static int generateDoctorId() {
        return doctorIdCounter.incrementAndGet();
    }

    public static int generateAppointmentId() {
        return appointmentIdCounter.incrementAndGet();
    }

    public static int generateBillId() {
        return billIdCounter.incrementAndGet();
    }
}
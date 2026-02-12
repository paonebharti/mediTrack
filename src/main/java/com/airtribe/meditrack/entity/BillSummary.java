package com.airtribe.meditrack.entity;

public final class BillSummary {

    private final int appointmentId;
    private final String patientName;
    private final String doctorName;
    private final double consultationFee;
    private final double tax;
    private final double totalAmount;

    public BillSummary(int appointmentId,
                       String patientName,
                       String doctorName,
                       double consultationFee,
                       double tax) {

        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.consultationFee = consultationFee;
        this.tax = tax;
        this.totalAmount = consultationFee + tax;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getTax() {
        return tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return  "\n========== BILL ==========" + "\n" +
                "Appointment ID : " + appointmentId + "\n" +
                "Patient Name   : " + patientName + "\n" +
                "Doctor Name    : " + doctorName + "\n" +
                "Consultation   : " + consultationFee + "\n" +
                "Tax            : " + tax + "\n" +
                "----------------------------\n" +
                "Total Amount   : " + totalAmount + "\n" +
                "Payment Mode   : CASH\n" +
                "============================\n";
    }
}
package com.org.hospital_management.auth.service;

public interface MailService {

    void sendForgotPasswordEmail(String to, String token);

    void sendWelcomeEmail(
            String email,
            String patientName
    );

    void sendAppointmentConfirmationEmail(
            String email,
            String patientName,
            String doctorName,
            String appointmentDate,
            String appointmentTime
    );

    void sendPrescriptionEmail(
            String email,
            String patientName,
            String doctorName,
            String diagnosis,
            String medicine,
            String dosage,
            String instructions
    );

}

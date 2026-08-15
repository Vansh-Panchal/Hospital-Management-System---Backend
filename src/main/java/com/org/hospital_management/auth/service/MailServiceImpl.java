package com.org.hospital_management.auth.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailServiceImpl implements MailService{
    private final JavaMailSender mailSender;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    public MailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendForgotPasswordEmail(
            String to,
            String token
    ) {

        String link =
                frontendUrl + "/reset-password?token=" + token;

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject("Reset Password");

        message.setText(
                "Click below link to reset password\n\n"
                        + link +
                        "\n\nThis link expires in 15 minutes."
        );

        mailSender.send(message);
    }

    @Override
    public void sendWelcomeEmail(String email, String patientName) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Welcome to HospitalOne ");
        message.setText(
                "Dear " + patientName + ",\n\n" +
                 "Welcome to our HospitalOne.\n\n" +
                        "You can now use our hospital services and receive important information regarding your" +
                        "appointments and prescriptions through email.\n\n" +

                        "Thankyou for choosing our hospital.\n\n" +

                        "Regards,\n" +

                        "HospitalOne"
        );
        mailSender.send(message);
    }

    @Override
    public void sendAppointmentConfirmationEmail(String email, String patientName, String doctorName,
                                                 String appointmentDate, String appointmentTime) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("Appointmet Confirmation");
        message.setText(
                "Dear " + patientName + ",\n\n" +
                        "Your appointment has been successfully booked.\n\n" +
                        "Appointment Details:\n" +
                        "Doctor : " + doctorName + "\n" +
                        "Date : " + appointmentDate + "\n" +
                        "Time : " + appointmentTime + "\n" +
                        "Please arrive at the hospital few minutes before your schedule appointment.\n\n" +
                        "Thankyou\n\n" +
                        "Regards,\n" +
                        "HospitalOne"
        );
        mailSender.send(message);
    }

    @Override
    public void sendPrescriptionEmail(
            String email,
            String patientName,
            String doctorName,
            String diagnosis,
            String medicines,
            String dosage,
            String instructions) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);

        message.setSubject("Your Prescription");

        message.setText(
                "Dear " + patientName + ",\n\n" +

                        "Your prescription has been issued by Dr. " + doctorName + ".\n\n" +

                        "Prescription Details:\n\n" +
                        "Diagnosis:\n" + diagnosis + "\n\n" +
                        "Medicines:\n" + medicines + "\n\n" +
                        "Dosage:\n" + dosage + "\n\n" +
                        "Instructions:\n" + instructions + "\n\n" +

                        "Please follow your doctor's instructions carefully.\n\n" +

                        "Regards,\n" +
                        "Hospital Management System"
        );

        mailSender.send(message);
    }
}

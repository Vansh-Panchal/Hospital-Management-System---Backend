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
}

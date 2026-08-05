package com.org.hospital_management.auth.service;

public interface MailService {

    void sendForgotPasswordEmail(String to, String token);
}

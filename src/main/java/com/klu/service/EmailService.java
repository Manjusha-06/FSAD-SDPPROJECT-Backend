package com.klu.service;

public interface EmailService {
    void sendRegistrationEmail(String toEmail, String username);
}
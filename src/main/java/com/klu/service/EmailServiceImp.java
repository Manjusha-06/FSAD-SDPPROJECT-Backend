package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImp implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendRegistrationEmail(String toEmail, String username) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Registration Successful - Student Activity Portal");
        message.setText(
            "Hello " + username + ",\n\n" +
            "Your registration was successful in the Student Activity Portal.\n" +
            "You can now log in and participate in extracurricular activities.\n\n" +
            "Regards,\nStudent Activity Portal Team"
        );

        mailSender.send(message);
    }
}
package com.hussain.camel_kafka_mail_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${fraud.email.to}")
    private String toEmail;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendFraudAlert(String message) {
        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(fromEmail);
        email.setTo(toEmail);
        email.setSubject("Fraud Alert");
        email.setText(message);
        mailSender.send(email);
    }
}
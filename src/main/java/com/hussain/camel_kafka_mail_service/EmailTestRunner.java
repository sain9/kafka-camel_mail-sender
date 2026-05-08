package com.hussain.camel_kafka_mail_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailTestRunner implements CommandLineRunner {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Override
    public void run(String... args) throws Exception {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("zordanmuhammad@gmail.com");
            message.setTo("officialhussain14@gmail.com");
            message.setSubject("Test Email");
            message.setText("If you receive this, email configuration works!");
            mailSender.send(message);
            System.out.println("✅ Test email sent successfully!");
        } catch (Exception e) {
            System.err.println("❌ Email test failed: " + e.getMessage());
        }
    }
}
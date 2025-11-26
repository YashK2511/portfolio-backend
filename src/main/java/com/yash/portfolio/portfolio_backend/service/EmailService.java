package com.yash.portfolio.portfolio_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendContactEmail(String name, String email, String message) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("yash140805@gmail.com"); // your receiving email
        mail.setSubject("New Contact Form Submission");
        mail.setText("Name: " + name + "\nEmail: " + email + "\nMessage: " + message);

        mailSender.send(mail);
    }
}
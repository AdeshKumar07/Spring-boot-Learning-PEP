package com.example.CRUD.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private JavaMailSender mailSender;

    @GetMapping("/test-mail")
    public String testMail() {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo("adeshak0707@gmail.com"); // apna email
        msg.setSubject("Spring Boot Test Mail");
        msg.setText("Bhai email system working 🚀");

        mailSender.send(msg);
        return "Mail Sent Successfully";
    }
}
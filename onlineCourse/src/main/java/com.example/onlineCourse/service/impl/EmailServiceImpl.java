//package com.example.onlineCourse.service.impl;
//
//import com.example.onlineCourse.service.interfaces.EmailService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class EmailServiceImpl implements EmailService {
//
//    private final JavaMailSender mailSender;
//
//    @Override
//    @Async
//    public void sendEmail(String toEmail, String subject, String body) {
//        try {
//            log.info("Attempting to send email to: {}", toEmail);
//            sendEmailAsync(toEmail, subject, body);
//        } catch (Exception e) {
//            log.error("Failed to send email to: {}. Error: {}", toEmail, e.getMessage(), e);
//        }
//    }
//
//    private void sendEmailAsync(String toEmail, String subject, String body) {
//        try {
//            SimpleMailMessage message = new SimpleMailMessage();
//            message.setFrom("learning.kart.23@gmail.com"); // Use email only, not display name
//            message.setTo(toEmail);
//            message.setSubject(subject);
//            message.setText(body);
//
//            mailSender.send(message);
//            log.info("Email sent successfully to: {}", toEmail);
//        } catch (Exception e) {
//            log.error("Failed to send email in async method to: {}. Error: {}", toEmail, e.getMessage(), e);
//            throw new RuntimeException("Email sending failed", e);
//        }
//    }
//}




package com.example.onlineCourse.service.impl;

import com.example.onlineCourse.service.interfaces.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;

@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {
    @Autowired
    private final JavaMailSender mailSender;

    @Override
    @Async
    public void sendEmail(String toEmail, String subject, String body) {
        try {
            sendEmailAsync(toEmail, subject, body);
        } catch (Exception e) {
           log.error("Failed to send email. toEmail={}", toEmail);
           e.printStackTrace();
        }
    }


    private void sendEmailAsync(String toEmail, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("Learning Kart <learning.kart.23@gmail.com>");
        message.setTo(toEmail);
        message.setText(body);
        message.setSubject(subject);
        mailSender.send(message);
        log.info("Email sent Successfully. toEmail={}", toEmail);
    }

}

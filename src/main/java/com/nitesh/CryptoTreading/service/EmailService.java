package com.nitesh.CryptoTreading.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender javaMailSender;

    // Constructor Injection (Recommended)
    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendVerificationOtpEmail(String email, String otp) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");

            helper.setTo(email);
            helper.setFrom("no-reply@cryptotreading.com"); // change to your email
            helper.setSubject("Verification Code");

            String body = """
                    <h2>Email Verification</h2>
                    <p>Your OTP code is:</p>
                    <h3>%s</h3>
                    <p>This code is valid for 5 minutes.</p>
                    """.formatted(otp);

            helper.setText(body, true); // true = HTML

            javaMailSender.send(mimeMessage);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send OTP email", e);
        }
    }
}

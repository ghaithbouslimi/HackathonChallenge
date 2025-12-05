package com.nird.nird.service;

import com.nird.nird.entity.User;
import com.nird.nird.entity.VerificationToken;
import com.nird.nird.repository.VerificationTokenRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class EmailVerificationService {

    private final VerificationTokenRepository tokens;
    private final JavaMailSender mailSender;

    public EmailVerificationService(VerificationTokenRepository tokens, JavaMailSender mailSender) {
        this.tokens = tokens;
        this.mailSender = mailSender;
    }

    public void sendVerificationEmail(User user) {
        String token = UUID.randomUUID().toString();
        VerificationToken vt = new VerificationToken();
        vt.setToken(token);
        vt.setUser(user);
        vt.setExpiryDate(LocalDateTime.now().plusHours(24));
        tokens.save(vt);

        String link = "http://localhost:8080/auth/verify?token=" + token;

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(user.getEmail());
        mail.setSubject("Verify your email");
        mail.setText("Click here to verify: " + link);

        mailSender.send(mail);
    }
}
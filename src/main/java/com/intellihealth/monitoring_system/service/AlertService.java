package com.intellihealth.monitoring_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.intellihealth.monitoring_system.model.Patient;

@Service
public class AlertService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmailAddress;
    
    // If alert.recipient.email is not provided, fall back to the sender address
    @Value("${alert.recipient.email:${spring.mail.username}}")
    private String alertRecipientEmail;

    public void sendHighHeartRateAlert(Patient patient, double heartRate) {
        // We use a try-catch in case the email fails to send
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmailAddress);
            message.setTo(alertRecipientEmail);
            message.setSubject("CRITICAL ALERT: High Heart Rate for Patient " + patient.getName());
            
            String text = String.format(
                "CRITICAL HEALTH ALERT\n\n" +
                "Patient: %s (ID: %d)\n" +
                "Room: %s\n" +
                "Issue: High Heart Rate Detected\n" +
                "Current Reading: %.1f bpm\n\n" +
                "Please attend to the patient immediately.",
                patient.getName(),
                patient.getId(),
                patient.getRoomNumber(),
                heartRate
            );
            
            message.setText(text);
            mailSender.send(message);

            System.out.println("!!! ALERT EMAIL SENT for Patient " + patient.getName() + " !!!");

        } catch (Exception e) {
            System.err.println("Error sending alert email");
            e.printStackTrace();
        }
    }
}
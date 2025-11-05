package com.intellihealth.monitoring_system.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.intellihealth.monitoring_system.Doctor;
import com.intellihealth.monitoring_system.repository.DoctorRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDefaultDoctor(DoctorRepository doctorRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            ensureUser(doctorRepository, passwordEncoder, "admin", "admin123", "Dr. Admin");
            ensureUser(doctorRepository, passwordEncoder, "yash", "yash123", "Dr. Yash");
        };
    }

    private void ensureUser(DoctorRepository doctorRepository,
                             PasswordEncoder passwordEncoder,
                             String username,
                             String rawPassword,
                             String fullName) {
        doctorRepository.findByUsername(username).ifPresentOrElse(existing -> {
            String pwd = existing.getPassword();
            boolean looksEncoded = pwd != null && pwd.startsWith("$2");
            if (!looksEncoded) {
                existing.setPassword(passwordEncoder.encode(rawPassword));
                if (existing.getFullName() == null || existing.getFullName().isBlank()) {
                    existing.setFullName(fullName);
                }
                doctorRepository.save(existing);
            }
        }, () -> {
            Doctor doctor = new Doctor();
            doctor.setUsername(username);
            doctor.setPassword(passwordEncoder.encode(rawPassword));
            doctor.setFullName(fullName);
            doctorRepository.save(doctor);
        });
    }
}



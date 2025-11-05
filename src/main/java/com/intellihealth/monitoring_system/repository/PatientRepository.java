package com.intellihealth.monitoring_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.intellihealth.monitoring_system.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    // Spring Data JPA automatically understands methods like findById, findAll, etc.
    // You can add custom queries here later if needed.
}
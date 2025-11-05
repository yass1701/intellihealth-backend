package com.intellihealth.monitoring_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.intellihealth.monitoring_system.model.VitalSign;

@Repository
public interface VitalSignRepository extends JpaRepository<VitalSign, Long> {
    List<VitalSign> findByPatientIdOrderByTimestampAsc(Long patientId);
    // We will add custom query methods here later for the historical charts
}
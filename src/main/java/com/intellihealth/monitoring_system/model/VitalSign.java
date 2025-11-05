package com.intellihealth.monitoring_system.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "vital_signs")
public class VitalSign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double heartRate;
    private double bloodPressureSystolic; // e.g., 120
    private double bloodPressureDiastolic; // e.g., 80
    private double oxygenLevel; // SpO2
    
    @Column(name = "measurement_time")
    private LocalDateTime timestamp;

    // This links the vital sign back to a patient
    // Many vital signs belong to one patient
    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;
}
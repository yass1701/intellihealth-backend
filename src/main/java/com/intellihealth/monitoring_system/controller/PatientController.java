package com.intellihealth.monitoring_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.intellihealth.monitoring_system.model.VitalSign;
import com.intellihealth.monitoring_system.repository.VitalSignRepository;

@RestController
@RequestMapping("/api/patients") // All endpoints in this file start with /api/patients
public class PatientController {

    @Autowired
    private VitalSignRepository vitalSignRepository;

    // This creates the GET /api/patients/{id}/vitals endpoint
    // For example: /api/patients/1/vitals
    @GetMapping("/{id}/vitals")
    public ResponseEntity<List<VitalSign>> getPatientVitals(@PathVariable("id") Long patientId) {
        
        // 1. Call the new repository method we just created
        List<VitalSign> vitals = vitalSignRepository.findByPatientIdOrderByTimestampAsc(patientId);
        
        // 2. Return the list as a JSON response
        return ResponseEntity.ok(vitals);
    }
}
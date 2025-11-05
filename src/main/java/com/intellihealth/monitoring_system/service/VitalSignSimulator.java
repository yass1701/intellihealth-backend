package com.intellihealth.monitoring_system.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.intellihealth.monitoring_system.model.Patient;
import com.intellihealth.monitoring_system.model.VitalSign;
import com.intellihealth.monitoring_system.repository.PatientRepository;
import com.intellihealth.monitoring_system.repository.VitalSignRepository;

@Service
@EnableScheduling
public class VitalSignSimulator {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private VitalSignRepository vitalSignRepository; // <-- 4. ADD THIS NEW REPOSITORY

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private AlertService alertService;

    private Random random = new Random();

    @Scheduled(fixedRate = 3000)
    @Transactional // <-- 5. ADD THIS (Good practice for saving data)
    public void simulateVitals() {
        
        // --- (This 'if' block for creating patients stays the same) ---
        if (patientRepository.count() == 0) {
            Patient p1 = new Patient();
            p1.setName("John Doe");
            p1.setAge(45);
            p1.setRoomNumber("101A");
            patientRepository.save(p1);

            Patient p2 = new Patient();
            p2.setName("Jane Smith");
            p2.setAge(32);
            p2.setRoomNumber("102B");
            patientRepository.save(p2);
        }

        // Now, get all patients and generate vitals for them
        for (Patient patient : patientRepository.findAll()) {
            
            // 1. Generate new vitals (same as before)
            double heartRate = 60 + (20 * random.nextDouble()); 
            double systolic = 110 + (20 * random.nextDouble()); 
            double diastolic = 70 + (10 * random.nextDouble()); 
            double oxygen = 95.0 + (4.0 * random.nextDouble()); 

            if (patient.getId() == 1L && random.nextInt(10) > 7) {
                heartRate = 125.0 + (10 * random.nextDouble());
            }

            if (heartRate > 120.0) {
                // alertService.sendHighHeartRateAlert(patient, heartRate); // Keep this commented out
            }

            // --- 6. NEW CODE TO SAVE TO DATABASE ---
            // Create a new VitalSign entity object
            VitalSign newVital = new VitalSign();
            newVital.setPatient(patient); // Link it to the patient
            newVital.setTimestamp(LocalDateTime.now());
            newVital.setHeartRate(Math.round(heartRate * 10.0) / 10.0);
            newVital.setBloodPressureSystolic(Math.round(systolic));
            newVital.setBloodPressureDiastolic(Math.round(diastolic));
            newVital.setOxygenLevel(Math.round(oxygen * 10.0) / 10.0);
            
            // Save the new entity to the database
            vitalSignRepository.save(newVital);
            // --- END OF NEW CODE ---


            // --- 7. MODIFIED CODE FOR WEBSOCKET ---
            // Now we build the map *from* our saved entity's data
            Map<String, Object> vitalsMap = new HashMap<>();
            vitalsMap.put("patientId", newVital.getPatient().getId());
            vitalsMap.put("heartRate", newVital.getHeartRate());
            vitalsMap.put("bloodPressureSystolic", newVital.getBloodPressureSystolic());
            vitalsMap.put("bloodPressureDiastolic", newVital.getBloodPressureDiastolic());
            vitalsMap.put("oxygenLevel", newVital.getOxygenLevel());
            vitalsMap.put("timestamp", newVital.getTimestamp().toString());

            
            // 2. Define the WebSocket topic destination
            String destination = "/topic/patient/" + patient.getId() + "/vitals";

            // 3. Log to console and send the message
            System.out.println("Sending vitals to " + destination + ": " + vitalsMap);
            messagingTemplate.convertAndSend(destination, vitalsMap);
        }
    }
}
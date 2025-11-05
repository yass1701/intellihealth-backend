package com.intellihealth.monitoring_system.controller;

import com.intellihealth.monitoring_system.Doctor;
import com.intellihealth.monitoring_system.dto.AuthRequest;
import com.intellihealth.monitoring_system.dto.AuthResponse;
import com.intellihealth.monitoring_system.repository.DoctorRepository;
import com.intellihealth.monitoring_system.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * This endpoint handles the LOGIN request.
     */
    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthRequest authRequest) throws Exception {
        try {
            // This line securely checks the username and password
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
        } catch (Exception e) {
            // If authentication fails (bad password), send a 401 Unauthorized error
            return ResponseEntity.status(401).body(new AuthResponse(null, "Incorrect username or password"));
        }

        // If authentication succeeds, get the user details
        final UserDetails userDetails = (UserDetails) doctorRepository.findByUsername(authRequest.getUsername()).get();

        // This is the line that generates the token
        final String token = jwtUtil.generateToken(userDetails);

        // Return the token to the user
        return ResponseEntity.ok(new AuthResponse(token, "Login successful"));
    }

    /**
     * This endpoint lets us create a new doctor with an ENCRYPTED password.
     */
    @PostMapping("/register")
    public Doctor saveDoctor(@RequestBody AuthRequest authRequest) {
        Doctor newDoctor = new Doctor();
        newDoctor.setUsername(authRequest.getUsername());
        
        // This line securely ENCODES the password
        newDoctor.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        
        newDoctor.setFullName("Dr. " + authRequest.getUsername());
        return doctorRepository.save(newDoctor);
    }
}
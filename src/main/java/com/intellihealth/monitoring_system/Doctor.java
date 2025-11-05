// Make sure this package name matches your file's location!
package com.intellihealth.monitoring_system; 

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "doctors")
public class Doctor implements UserDetails { // <-- This is the main change

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;
    
    private String password; // This will store the *encoded* password
    private String fullName;

    // --- METHODS REQUIRED BY UserDetails ---
    // Spring Security will use these methods.

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // We can add roles here later (e.g., "ROLE_DOCTOR", "ROLE_ADMIN")
        return List.of(); 
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
    // --- END OF UserDetails METHODS ---
}
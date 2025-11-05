package com.intellihealth.monitoring_system.security;

import java.security.Key;

import io.jsonwebtoken.security.Keys;

public class JwtConstants {
    // We create ONE single key for the whole application
    public static final Key SECRET_KEY = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256);
}
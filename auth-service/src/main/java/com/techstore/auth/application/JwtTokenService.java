package com.techstore.auth.application;

public interface JwtTokenService {
    String generateToken(String username);
}
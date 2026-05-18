package com.techstore.auth.application;

public record RegisterUserRequest(String username, String email, String password) {}
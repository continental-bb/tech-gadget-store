package com.techstore.auth.domain;

public record UserRegisteredEvent(String userId, String username, String email) {}
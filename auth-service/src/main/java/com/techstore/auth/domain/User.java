package com.techstore.auth.domain;
import java.util.UUID;

public class User {
    private final String id;
    private final String username;
    private final String email;
    private final String password;
    private final boolean active;

    public User(String username, String email, String password) {
        this.id = UUID.randomUUID().toString();
        this.username = username;
        this.email = email;
        this.password = password;
        this.active = true;
    }

    // Getters only (immutable = safer)
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public boolean isActive() { return active; }
}
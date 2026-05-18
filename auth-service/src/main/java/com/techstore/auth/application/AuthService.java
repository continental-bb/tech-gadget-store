package com.techstore.auth.application;

import com.techstore.auth.domain.User;
import com.techstore.auth.domain.UserRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final EventPublisher eventPublisher;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService; // ✅ Changed from JwtTokenProvider to interface

    public User register(RegisterUserRequest req) {
        String encodedPassword = passwordEncoder.encode(req.password());
        User user = new User(req.username(), req.email(), encodedPassword);
        userRepository.save(user);
        
        eventPublisher.publish("user.registered", new UserRegisteredEvent(
            user.getId(), user.getUsername(), user.getEmail()
        ));
        return user;
    }

    public String login(LoginRequest req) {
        User user = userRepository.findByUsername(req.username())
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        if (!passwordEncoder.matches(req.password(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return jwtTokenService.generateToken(user.getUsername()); // ✅ Use interface method
    }
}
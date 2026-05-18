package com.techstore.auth.application;
import com.techstore.auth.domain.User;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByUsername(String username);
}
package com.techstore.auth.infrastructure;
import com.techstore.auth.application.UserRepository;
import com.techstore.auth.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    private final UserJpaRepository jpaRepo;

    @Override
    public User save(User user) {
        UserJpaEntity entity = new UserJpaEntity();
        entity.setId(user.getId());
        entity.setUsername(user.getUsername());
        entity.setEmail(user.getEmail());
        entity.setPassword(user.getPassword());
        entity.setActive(user.isActive());
        return mapToDomain(jpaRepo.save(entity));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaRepo.findByUsername(username).map(this::mapToDomain);
    }

    private User mapToDomain(UserJpaEntity e) {
        return new User(e.getUsername(), e.getEmail(), e.getPassword());
    }
}
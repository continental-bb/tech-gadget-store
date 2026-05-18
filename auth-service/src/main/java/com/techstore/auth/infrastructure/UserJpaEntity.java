package com.techstore.auth.infrastructure;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor
public class UserJpaEntity {
    @Id private String id;
    private String username;
    private String email;
    private String password;
    private boolean active;
}
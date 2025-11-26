package com.assignment.backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assignment.backend.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}

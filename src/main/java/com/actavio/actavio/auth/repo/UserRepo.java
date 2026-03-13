package com.actavio.actavio.auth.repo;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.actavio.actavio.auth.model.User;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}

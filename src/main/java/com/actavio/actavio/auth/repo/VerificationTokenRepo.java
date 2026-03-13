package com.actavio.actavio.auth.repo;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.actavio.actavio.auth.model.VerificationToken;

public interface VerificationTokenRepo extends JpaRepository<VerificationToken, Long> {
    Optional<VerificationToken> findByToken(String token);
}

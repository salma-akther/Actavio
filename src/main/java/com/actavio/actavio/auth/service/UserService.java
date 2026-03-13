package com.actavio.actavio.auth.service;


import com.actavio.actavio.auth.model.User;
import com.actavio.actavio.auth.model.VerificationToken;
import com.actavio.actavio.auth.repo.UserRepo;
import com.actavio.actavio.auth.repo.VerificationTokenRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepo userRepository;
    private final VerificationTokenRepo tokenRepository;

    public UserService(UserRepo userRepository, VerificationTokenRepo tokenRepository) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
    }

    // Registrierung
    public User registerUser(String username, String email, String password) {
        User user = new User(username, email, password);
        user.setEmailVarified(false); // zunächst deaktiviert
        userRepository.save(user);

        // Token erstellen
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = new VerificationToken(token, user, LocalDateTime.now().plusHours(24));
        tokenRepository.save(verificationToken);

        // Email-Versand simuliert
        System.out.println("Verification token: " + token);

        return user;
    }

    // Token validieren
    public boolean verifyToken(String token) {
        var optToken = tokenRepository.findByToken(token);
        if (optToken.isEmpty()) return false;

        VerificationToken vToken = optToken.get();
        if (vToken.getExpiryDate().isBefore(LocalDateTime.now())) return false;

        User user = vToken.getUser();
        user.setEmailVarified(true);
        userRepository.save(user);

        tokenRepository.delete(vToken);
        return true;
    }

    // Login
    public boolean login(String usernameOrEmail, String password) {
        var userOpt = userRepository.findByUsername(usernameOrEmail)
                .or(() -> userRepository.findByEmail(usernameOrEmail));

        if (userOpt.isEmpty()) return false;

        User user = userOpt.get();
        return user.isEmailVarified() && user.getPassword().equals(password);
    }
}

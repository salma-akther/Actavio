package com.actavio.actavio.auth.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@Table(name = "verification_tokens")
public class VerificationToken {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String token;
        private LocalDateTime expiryDate;

        @ManyToOne
        @JoinColumn(name = "user_id", nullable = false)
        private User user;

        public VerificationToken() {}

        public VerificationToken(String token, User user, LocalDateTime expiryDate) {
            this.token = token;
            this.user = user;
            this.expiryDate = expiryDate;
        }

        public Long getId() { return id; }
        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }
        public LocalDateTime getExpiryDate() { return expiryDate; }
        public void setExpiryDate(LocalDateTime expiryDate) { this.expiryDate = expiryDate; }
        public User getUser() { return user; }
        public void setUser(User user) { this.user = user; }
    }


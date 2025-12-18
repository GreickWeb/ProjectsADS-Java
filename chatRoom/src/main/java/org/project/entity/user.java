package org.project.entity;

import java.time.Instant;
import java.util.Objects;

public final class user {
    private final String username;
    private final String email;
    private final Instant loggedAt;

    public user(String username, String email) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome de usuário não pode ser vazio.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio.");
        }
        this.username = username.trim();
        this.email = email.trim();
        this.loggedAt = Instant.now();
    }

    public user(String username, String email, Instant loggedAt) {
        this.username = username;
        this.email = email;
        this.loggedAt = loggedAt;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Instant getLoggedAt() {
        return loggedAt;
    }

    @Override
    public boolean equals(Object newUser) {
        if (this == newUser) return true;
        if (!(newUser instanceof user)) return false;
        user User = (user) newUser;
        return username.equalsIgnoreCase(User.username) || email.equalsIgnoreCase(User.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username.toLowerCase(), email.toLowerCase());
    }

    @Override
    public String toString() {
        return username + " <" + email + ">";
    }
}

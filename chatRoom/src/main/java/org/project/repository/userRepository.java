package org.project.repository;


import org.project.entity.user;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class userRepository {
    private static final int MAX_CONCURRENT_USERS = 10;
    private final List<user> loggedUsers = new ArrayList<>();

    public boolean login(user usernew) {
        if (loggedUsers.size() >= MAX_CONCURRENT_USERS) {
            return false;
        }
        if (findByUsername(usernew.getUsername()).isPresent()) {
            // Usuário com mesmo nome já logado
            return false;
        }
        loggedUsers.add(usernew);
        return true;
    }

    public boolean logout(String username) {
        Optional<user> found = findByUsername(username);
        if (found.isEmpty()) {
            return false;
        }
        return loggedUsers.remove(found.get());
    }

    public Optional<user> findByUsername(String username) {
        return loggedUsers.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }

    public List<user> listLoggedUsers() {
        return Collections.unmodifiableList(new ArrayList<>(loggedUsers));
    }

    public int count() {
        return loggedUsers.size();
    }
}

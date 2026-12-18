package com.example.operationsapi.service;

import java.util.ArrayList;
import java.util.List;
import com.example.operationsapi.model.User;

public class UserService {
    private final List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(1, "Asha Rao", "asha@example.com", "Employee"));
        users.add(new User(2, "Ravi Shah", "ravi@example.com", "Manager"));
    }

    public List<User> listUsers() {
        return new ArrayList<>(users);
    }

    public User findUserById(int id) {
        return users.stream()
            .filter(user -> user.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    public User createUser(String name, String email, String role) {
        requireText(name, "Name");
        requireText(email, "Email");
        requireText(role, "Role");

        User created = new User(users.size() + 1,
            name.trim(), email.trim(), role.trim());
        users.add(created);
        return created;
    }

    private void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}